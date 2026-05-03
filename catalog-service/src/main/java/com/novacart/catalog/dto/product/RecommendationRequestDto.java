package com.novacart.catalog.dto.product;

import lombok.Data;

@Data
public class RecommendationRequestDto {
    private String productId;
    private String category;
    private int limit = 5;
}
