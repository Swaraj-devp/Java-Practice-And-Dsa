package com.nt.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.Dto.ProductRequestDTO;
import com.nt.Dto.ProductResponseDTO;
import com.nt.Entity.Product;
import com.nt.Mapper.ProductMapper;
import com.nt.Repository.ProductRepository;

@Service
public class ProductService {

	private static ProductService instance;

	private final ProductRepository productRepository;

	@Autowired
	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;

	}

	public static ProductService getInstance(ProductRepository repository) {
		if (instance == null) {
			synchronized (ProductService.class) {
				if (instance == null) {
					instance = new ProductService(repository);
				}
			}
		}
		return instance;
	}

	public ProductResponseDTO addProduct(ProductRequestDTO requestDTO) {
		Product product = ProductMapper.toEntity(requestDTO);
		Product saved = productRepository.save(product);
		return ProductMapper.toDto(saved);
	}

	public ProductResponseDTO getProduct(Long id) {
		Optional<Product> product = productRepository.findById(id);
		return product.map(ProductMapper::toDto).orElse(null);
	}
}
