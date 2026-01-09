
package com.nt.service;

import org.springframework.stereotype.Service;

import com.nt.Entity.Product;
import com.nt.Repository.ProductRepository;
import com.nt.dto.ProductRequestDTO;
import com.nt.dto.ProductResponseDTO;
import com.nt.mapper.ProductMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

	private final ProductRepository repository;

	private final ProductMapper mapper;

	public ProductResponseDTO addProduct(ProductRequestDTO dto) {
		validate(dto);
		Product product = mapper.toEntity(dto);
		Product saved = repository.save(product);
		return mapper.toDto(saved);
	}

	private void validate(ProductRequestDTO dto) {
		if (dto.getName() == null || dto.getName().isBlank()) {
			throw new IllegalArgumentException("Product name must not be empty");
		}
	}

	

	private static String formatProductName(String name) {
		return name.trim().toUpperCase();

	}

	private final String buildProductCode(String name) {
		return "PROD-" + name.toUpperCase();
	}
	
	public ProductResponseDTO getFormattedProductDetails(Long id) {
		Product product = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));

		String formattedName = formatProductName(product.getName());
		Product formatted = Product.builder().id(product.getId()).name("Formatted: " + formattedName).build();

		return mapper.toDto(formatted);
	}

}
