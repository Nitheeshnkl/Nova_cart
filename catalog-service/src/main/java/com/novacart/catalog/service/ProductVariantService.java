package com.novacart.catalog.service;

import com.novacart.catalog.dto.product.ProductResponseDto;
import com.novacart.catalog.dto.product_variant.ProductVariantResponseDto;
import com.novacart.catalog.dto.product_variant.UpdateProductVariantRequestDto;
import com.novacart.catalog.entity.ProductVariant;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

public interface ProductVariantService {
    ProductVariantResponseDto createProductVariant(String productId, Map<String, String> attributes, BigDecimal price, String sku, Integer initialStock, Integer reorderLevel);
    List<ProductVariantResponseDto> getVariantsByProductId(String productId);
    ProductVariantResponseDto updateProductVariant(Long variantId, UpdateProductVariantRequestDto updateDTO);
    void deleteProductVariant(Long variantId);
    List<ProductVariant> getProductVariantByIds(Set<Long> variantIds);
    ProductVariant getVariantById(Long variantId);
    void saveProductVariant(ProductVariant productVariant);
}
