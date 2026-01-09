package com.nt.mapper;

import com.nt.Dto.ProductRequestDTO;
import com.nt.Dto.ProductResponseDTO;
import com.nt.entity.Product;

public class ProductMapper {

    public static Product toEntity(ProductRequestDTO dto) {
        return new Product(null, dto.getName(), dto.getDescription(), dto.getPrice(), dto.getQuantity());
    }

    public static ProductResponseDTO toResponseDTO(Product product) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());
        return dto;
    }
}
