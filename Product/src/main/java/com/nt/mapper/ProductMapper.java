package com.nt.mapper;

import org.springframework.stereotype.Component;

import com.nt.dto.ProductRequestDTO;
import com.nt.dto.ProductResponseDto;
import com.nt.entity.Product;

@Component
public class ProductMapper {

	public Product toEntity(ProductRequestDTO dto) {

		Product product = new Product();
		product.setName(dto.getName());
		product.setDescription(dto.getDescription());
		product.setPrice(dto.getPrice());
		product.setQuantity(dto.getQuantity());
		return product;
	}

	public ProductResponseDto toDto(Product product) {

		ProductResponseDto dto = new ProductResponseDto();

		dto.setId(product.getId());
		dto.setName(product.getName());
		dto.setDescription(product.getDescription());
		dto.setPrice(product.getPrice());
		dto.setQuantity(product.getQuantity());
		return dto;

	}

}
