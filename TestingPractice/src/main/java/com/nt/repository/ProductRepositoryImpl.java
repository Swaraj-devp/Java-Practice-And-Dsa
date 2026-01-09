package com.nt.repository;

import com.nt.entity.Product;

import java.util.*;

public class ProductRepositoryImpl implements ProductRepository {
    private Map<Long, Product> productMap = new HashMap<>();
    private long idCounter = 1;

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(idCounter++);
        }
        productMap.put(product.getId(), product);
        return product;
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(productMap.get(id));
    }
    
    @Override
    public Optional<Product> findByProductName(String name) {
        return productMap.values().stream()
                .filter(p -> p.getName().equals(name))
                .findFirst();
    }



    @Override
    public void deleteById(Long id) {
        productMap.remove(id);
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(productMap.values());
    }
}
