package com.kudev.productsystem.application;

import com.kudev.productsystem.domain.Product;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateProductUseCase {

    private final ProductRepository products;

    public UpdateProductUseCase(ProductRepository products) {
        this.products = products;
    }

    @Transactional
    public ProductResult execute(UpdateProductCommand command) {
        Product product = products.findById(command.id())
                .orElseThrow(() -> new ProductNotFoundException(command.id()));

        product.update(command.name(), command.description(), command.price());

        return ProductResult.from(products.save(product));
    }
}