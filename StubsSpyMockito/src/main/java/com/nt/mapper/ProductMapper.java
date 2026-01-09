package com.nt.mapper;

import org.springframework.stereotype.Component;

import com.nt.Entity.Product;
import com.nt.dto.ProductRequestDTO;
import com.nt.dto.ProductResponseDTO;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequestDTO dto) {
        return Product.builder()
                .name(dto.getName())
                .build();
    }

    public ProductResponseDTO toDto(Product product) {
        return new ProductResponseDTO(product.getId(), product.getName());
    }
}
