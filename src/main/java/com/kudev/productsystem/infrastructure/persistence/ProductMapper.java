package com.kudev.productsystem.infrastructure.persistence;

import com.kudev.productsystem.domain.Product;

final class ProductMapper {

    private ProductMapper() {}

    static ProductJpaEntity toEntity(Product product) {
        return new ProductJpaEntity(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock(),
                product.isActive());
    }

    static Product toDomain(ProductJpaEntity entity) {
        return Product.restore(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getPrice(),
                entity.getStock(),
                entity.isActive());
    }
}