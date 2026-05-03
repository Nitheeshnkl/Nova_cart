package com.novacart.catalog.service;

import com.novacart.catalog.dto.product.ProductCacheDto;
import com.novacart.catalog.dto.product.RecommendationRequestDto;

import java.util.List;

public interface RecommendationService {
    List<ProductCacheDto> getRecommendations(RecommendationRequestDto request);
}
