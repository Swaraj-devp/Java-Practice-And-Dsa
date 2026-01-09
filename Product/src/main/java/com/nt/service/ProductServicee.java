package com.nt.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.dto.ProductRequestDTO;
import com.nt.dto.ProductResponseDto;
import com.nt.entity.Product;
import com.nt.mapper.ProductMapper;
import com.nt.repository.ProductRepository;

@Service
public class ProductServicee {

    private final ProductRepository productRepository;
    private final ProductMapper mapper;

    @Autowired
    public ProductServicee(ProductRepository productRepository, ProductMapper mapper) {
        this.productRepository = productRepository;
        this.mapper = mapper;
    }

    public ProductResponseDto addProduct(ProductRequestDTO dto) {
        Product product = mapper.toEntity(dto);
        return mapper.toDto(productRepository.save(product));
    }

    public ProductResponseDto getProductById(Long id) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        return optionalProduct.map(mapper::toDto).orElse(null);
    }

    public List<ProductResponseDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public ProductResponseDto updateProduct(Long id, ProductRequestDTO requestDTO) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        if (optionalProduct.isPresent()) {
            Product product = optionalProduct.get();
            product.setName(requestDTO.getName());
            product.setDescription(requestDTO.getDescription());
            product.setPrice(requestDTO.getPrice());
            product.setQuantity(requestDTO.getQuantity());
            return mapper.toDto(productRepository.save(product));
        }
        return null;
    }

    public boolean deleteProduct(Long id) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        if (optionalProduct.isPresent()) {
            productRepository.delete(optionalProduct.get());
            return true;
        }
        return false;
    }
}
