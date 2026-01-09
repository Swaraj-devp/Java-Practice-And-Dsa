package com.nt.Stubs;

import org.mockito.InjectMocks;
import org.mockito.Mock;

import com.nt.mapper.ProductMapper;
import com.nt.repository.ProductRepository;
import com.nt.service.ProductService;

class ProductServiceTest {

	
	@Mock
	private ProductRepository productRepository;
	
	
	@Mock
	private ProductMapper mapper;
	
	@InjectMocks
	private ProductService productService;
	
	
	 

}
