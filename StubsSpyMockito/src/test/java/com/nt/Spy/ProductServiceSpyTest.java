package com.nt.Spy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.nt.Entity.Product;
import com.nt.Repository.ProductRepository;
import com.nt.dto.ProductResponseDTO;
import com.nt.mapper.ProductMapper;
import com.nt.service.ProductService;

@ExtendWith(MockitoExtension.class)
public class ProductServiceSpyTest {

	@Mock
	private ProductRepository repository;

	@Spy
	private ProductMapper mapper;

	@Spy
	@InjectMocks
	private ProductService productService;

	private Product product;

	@BeforeEach
	void setup() {
		product = Product.builder().id(1L).name("mouse").build();
	}

	@Test
    void test_getFormattedProductDetails_withSpy() {
      
        when(repository.findById(1L)).thenReturn(Optional.of(product));

      
        ProductResponseDTO response = productService.getFormattedProductDetails(1L);

        
        assertNotNull(response);
        assertEquals("Formatted: MOUSE", response.getName());

       
        verify(repository).findById(1L);
        verify(mapper).toDto(any(Product.class));
      
    }
}
