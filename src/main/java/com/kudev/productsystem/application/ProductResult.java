package com.kudev.productsystem.application;

import com.kudev.productsystem.domain.Product;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductResult(
        UUID id,
        String name,
        String description,
        BigDecimal price,
        int stock,
        boolean active) {

    static ProductResult from(Product product) {
        return new ProductResult(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock(),
                product.isActive());
    }
}