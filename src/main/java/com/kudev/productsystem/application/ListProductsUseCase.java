package com.kudev.productsystem.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ListProductsUseCase {

    private final ProductRepository products;

    public ListProductsUseCase(ProductRepository products) {
        this.products = products;
    }

    @Transactional(readOnly = true)
    public List<ProductResult> execute() {
        return products.findAll().stream().map(ProductResult::from).toList();
    }
}