package com.novacart.catalog.service.impl;

import com.novacart.catalog.dto.product.ProductCacheDto;
import com.novacart.catalog.dto.product.RecommendationRequestDto;
import com.novacart.catalog.repository.ProductRepository;
import com.novacart.catalog.service.RecommendationService;
import com.openai.client.OpenAIClient;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import com.openai.models.chat.completions.ChatCompletionUserMessageParam;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class RecommendationServiceImpl implements RecommendationService {

    private final OpenAIClient openAIClient;
    private final ProductRepository productRepository;
    private final RedisTemplate<String, Object> objectRedisTemplate;

    private static final String CACHE_PREFIX = "Recommendations:";
    private static final Duration CACHE_TTL = Duration.ofHours(24);

    @Override
    public List<ProductCacheDto> getRecommendations(RecommendationRequestDto request) {
        String cacheKey = CACHE_PREFIX + (request.getProductId() != null
                ? request.getProductId() : request.getCategory());

        Object cached = objectRedisTemplate.opsForValue().get(cacheKey);
        if (cached instanceof List<?> list && !list.isEmpty()) {
            log.info("Recommendations cache hit: {}", cacheKey);
            return (List<ProductCacheDto>) list;
        }

        List<String> productNames = productRepository.findAll().stream()
                .limit(20)
                .map(p -> {
                    String catName = p.getCategories().stream()
                            .findFirst()
                            .map(c -> c.getName())
                            .orElse("Uncategorized");
                    return p.getName() + " (category: " + catName + ")";
                })
                .collect(Collectors.toList());

        String userQuery = request.getProductId() != null
                ? "Products similar to product ID " + request.getProductId()
                : "Top products in category: " + request.getCategory();

        String prompt = String.format(
                "You are a product recommendation engine. Available products: [%s]. " +
                "Return a JSON array of product name strings (max %d) for: %s. " +
                "Return ONLY the JSON array, no explanation.",
                String.join(", ", productNames), request.getLimit(), userQuery
        );

        try {
            var completion = openAIClient.chat().completions().create(
                    ChatCompletionCreateParams.builder()
                            .model("gpt-4o-mini")
                            .maxTokens(200)
                            .addMessage(ChatCompletionUserMessageParam.builder()
                                    .content(prompt).build())
                            .build()
            );

            String responseText = completion.choices().get(0)
                    .message().content().orElse("[]");

            List<ProductCacheDto> results = productRepository.findAll().stream()
                    .filter(p -> responseText.contains(p.getName()))
                    .limit(request.getLimit())
                    .map(p -> new ProductCacheDto(
                            p.getId(), p.getName(), p.getDescription(),
                            p.getImageUrl(), p.getPrice(), 0, null, null))
                    .collect(Collectors.toList());

            objectRedisTemplate.opsForValue().set(cacheKey, results, CACHE_TTL);
            return results;

        } catch (Exception e) {
            log.error("OpenAI recommendation failed: {}", e.getMessage());
            return Collections.emptyList();
        }
    }
}
