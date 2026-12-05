package com.kudev.productsystem.infrastructure.persistence;

import com.kudev.productsystem.application.ProductRepository;
import com.kudev.productsystem.domain.Product;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
class JpaProductRepository implements ProductRepository {

    private final SpringDataProductRepository jpa;

    JpaProductRepository(SpringDataProductRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Product save(Product product) {
        ProductJpaEntity saved = jpa.save(ProductMapper.toEntity(product));
        return ProductMapper.toDomain(saved);
    }

    @Override
    public Optional<Product> findById(UUID id) {
        return jpa.findById(id).map(ProductMapper::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return jpa.findAll(Sort.by("name")).stream()
                .map(ProductMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(UUID id) {
        jpa.deleteById(id);
    }
}