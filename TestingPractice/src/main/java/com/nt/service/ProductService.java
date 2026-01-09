package com.nt.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.nt.Dto.ProductRequestDTO;
import com.nt.Dto.ProductResponseDTO;
import com.nt.entity.Product;
import com.nt.mapper.ProductMapper;
import com.nt.repository.ProductRepository;

public class ProductService {
    private final ProductRepository productRepository;

    
    public ProductService() {
		this.productRepository = null;
		// TODO Auto-generated constructor stub
	}
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

	public ProductResponseDTO addProduct(ProductRequestDTO dto) {
        Product product = ProductMapper.toEntity(dto);
        Product saved = productRepository.save(product);
        return ProductMapper.toResponseDTO(saved);
    }

    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {
        Optional<Product> optional = productRepository.findById(id);
        if (optional.isEmpty()) {
            throw new RuntimeException("Product not found");
        }
        Product existing = optional.get();
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());
        existing.setQuantity(dto.getQuantity());
        Product updated = productRepository.save(existing);
        return ProductMapper.toResponseDTO(updated);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public ProductResponseDTO getProduct(Long id) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found"));
        return ProductMapper.toResponseDTO(product);
    }
    
    public ProductResponseDTO getProductByName(String name) {
        Product product = productRepository.findByProductName(name)
            .orElseThrow(() -> new RuntimeException("Product not found"));
        return ProductMapper.toResponseDTO(product);
    }

    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll().stream()
            .map(ProductMapper::toResponseDTO)
            .collect(Collectors.toList());
    }
}
