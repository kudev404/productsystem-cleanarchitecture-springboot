package com.kudev.productsystem.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class GetProductUseCase {

    private final ProductRepository products;

    public GetProductUseCase(ProductRepository products) {
        this.products = products;
    }

    @Transactional(readOnly = true)
    public ProductResult execute(UUID id) {
        return products.findById(id)
                .map(ProductResult::from)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
}