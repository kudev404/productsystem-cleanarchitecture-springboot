package com.kudev.productsystem.application;

import com.kudev.productsystem.domain.Product;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateProductUseCase {

    private final ProductRepository products;

    public CreateProductUseCase(ProductRepository products) {
        this.products = products;
    }

    @Transactional
    public ProductResult execute(CreateProductCommand command) {
        Product product = Product.create(
                command.name(), command.description(), command.price(), command.stock());
        return ProductResult.from(products.save(product));
    }
}