package com.nt.repository;

import java.util.List;
import java.util.Optional;

import com.nt.entity.Product;

public interface ProductRepository {

	Product save(Product product);

	Optional<Product> findById(Long id);

	void deleteById(Long id);

	List<Product> findAll();

	Optional<Product> findByProductName(String name);

	
}
