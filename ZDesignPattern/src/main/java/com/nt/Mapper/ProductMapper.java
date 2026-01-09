package com.nt.Mapper;

import com.nt.Dto.ProductRequestDTO;
import com.nt.Dto.ProductResponseDTO;
import com.nt.Entity.Product;

public class ProductMapper {

	public static Product toEntity(ProductRequestDTO dto) {
		Product product = new Product();
		product.setName(dto.getName());
		product.setPrice(dto.getPrice());
		return product;
	}

	public static ProductResponseDTO toDto(Product product) {
		ProductResponseDTO dto = new ProductResponseDTO();
		dto.setId(product.getId());
		dto.setName(product.getName());
		dto.setPrice(product.getPrice());
		return dto;
	}

}
