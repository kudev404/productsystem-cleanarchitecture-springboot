package com.kudev.productsystem.application;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProductUseCasesTest {

    private final InMemoryProductRepository repository = new InMemoryProductRepository();
    private final CreateProductUseCase create = new CreateProductUseCase(repository);
    private final UpdateProductUseCase update = new UpdateProductUseCase(repository);
    private final DeleteProductUseCase delete = new DeleteProductUseCase(repository);
    private final GetProductUseCase get = new GetProductUseCase(repository);

    @Test
    void createsAndRetrievesAProduct() {
        ProductResult created = create.execute(
                new CreateProductCommand("Mouse", "Inalámbrico", new BigDecimal("50.00"), 10));

        ProductResult found = get.execute(created.id());

        assertThat(found.name()).isEqualTo("Mouse");
        assertThat(found.stock()).isEqualTo(10);
    }

    @Test
    void updatesNameAndPrice() {
        ProductResult created = create.execute(
                new CreateProductCommand("Mouse", null, new BigDecimal("50.00"), 10));

        ProductResult updated = update.execute(
                new UpdateProductCommand(created.id(), "Mouse Pro", null, new BigDecimal("80.00")));

        assertThat(updated.name()).isEqualTo("Mouse Pro");
        assertThat(updated.price()).isEqualByComparingTo("80.00");
    }

    @Test
    void updatingAMissingProductFails() {
        UUID missing = UUID.randomUUID();

        assertThatThrownBy(() -> update.execute(
                new UpdateProductCommand(missing, "X", null, BigDecimal.ONE)))
                .isInstanceOf(ProductNotFoundException.class);
    }

    @Test
    void deletedProductCannotBeFound() {
        ProductResult created = create.execute(
                new CreateProductCommand("Mouse", null, new BigDecimal("50.00"), 10));

        delete.execute(created.id());

        assertThatThrownBy(() -> get.execute(created.id()))
                .isInstanceOf(ProductNotFoundException.class);
    }
}