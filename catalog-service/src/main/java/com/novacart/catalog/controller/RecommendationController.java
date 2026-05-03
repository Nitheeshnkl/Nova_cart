package com.novacart.catalog.controller;

import com.novacart.catalog.dto.product.ProductCacheDto;
import com.novacart.catalog.dto.product.RecommendationRequestDto;
import com.novacart.catalog.service.RecommendationService;
import com.novacart.common.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    @PostMapping("/recommendations")
    public ResponseEntity<ApiResponse<List<ProductCacheDto>>> recommend(
            @RequestBody RecommendationRequestDto request) {
        List<ProductCacheDto> results = recommendationService.getRecommendations(request);
        return ResponseEntity.ok(new ApiResponse<>(LocalDateTime.now(), results, 200));
    }
}
