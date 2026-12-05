package com.kudev.productsystem.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProductTest {

    @Test
    void priceMustBeGreaterThanZero() {
        assertThatThrownBy(() -> Product.create("Mouse", null, BigDecimal.ZERO, 10))
                .isInstanceOf(DomainException.class)
                .hasMessageContaining("precio");
    }

    @Test
    void cannotDecreaseMoreStockThanAvailable() {
        Product product = Product.create("Mouse", null, new BigDecimal("50.00"), 5);

        assertThatThrownBy(() -> product.decreaseStock(6))
                .isInstanceOf(DomainException.class)
                .hasMessageContaining("Stock insuficiente");
    }

    @Test
    void inactiveProductCannotBeSold() {
        Product product = Product.create("Mouse", null, new BigDecimal("50.00"), 5);
        product.deactivate();

        assertThatThrownBy(() -> product.decreaseStock(1))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void decreaseStockReducesAvailableUnits() {
        Product product = Product.create("Mouse", null, new BigDecimal("50.00"), 5);

        product.decreaseStock(2);

        assertThat(product.getStock()).isEqualTo(3);
    }
}