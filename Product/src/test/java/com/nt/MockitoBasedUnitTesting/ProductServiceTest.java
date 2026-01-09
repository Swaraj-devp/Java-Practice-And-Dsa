package com.nt.MockitoBasedUnitTesting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.nt.dto.ProductRequestDTO;
import com.nt.dto.ProductResponseDto;
import com.nt.entity.Product;
import com.nt.mapper.ProductMapper;
import com.nt.repository.ProductRepository;
import com.nt.service.ProductService;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

	@Mock
	private ProductRepository productRepository;

	@Mock
	private ProductMapper mapper;

	@InjectMocks
	private ProductService productService;

	@Test
	public void testAddProduct() {

		ProductRequestDTO dto = new ProductRequestDTO("Phone", "Iphone", 12000, 1);
		Product product = new Product(1L, "Phone", "Smartphone", 1000.0, 5);
		ProductResponseDto responseDto = new ProductResponseDto(1L, "Phone", "Smartphone", 1000.0, 5);

		when(mapper.toEntity(dto)).thenReturn(product);
		when(productRepository.save(product)).thenReturn(product);
		when(mapper.toDto(product)).thenReturn(responseDto);

		ProductResponseDto actualResponse = productService.addProduct(dto);

		assertNotNull(actualResponse);
		assertEquals(responseDto.getName(), actualResponse.getName());
		assertEquals(responseDto.getPrice(), actualResponse.getPrice());

		verify(productRepository, times(1)).save(product);
		verify(mapper, times(1)).toEntity(dto);
		verify(mapper, times(1)).toDto(product);
	}

	@Test
	public void testGetProductById() {

		Product product = new Product(1L, "Phone", "Smartphone", 1000.0, 5);

		ProductResponseDto responseDto = new ProductResponseDto(1L, "Phone", "Smartphone", 1000.0, 5);

		when(productRepository.findById(1L)).thenReturn(Optional.of(product));

		when(mapper.toDto(product)).thenReturn(responseDto);

		ProductResponseDto actualResponse = productService.getProductById(1L);

		assertNotNull(actualResponse);

		assertEquals(responseDto.getName(), actualResponse.getName());

		verify(productRepository).findById(1L);
		verify(mapper).toDto(product);
	}

	@Test
	public void testAllProduct() {

		List<Product> products = List.of(

				new Product(1L, "Phone", "Smartphone", 1000.0, 5), new Product(2L, "Iphone", "Iphone Apple", 12000, 1)

		);

		List<ProductResponseDto> responseDtos = List.of(

				new ProductResponseDto(1L, "Phone", "SmarthPhone", 1000.0, 5),
				new ProductResponseDto(2L, "Iphone", "Iphone Apple", 12000, 1)

		);

		when(productRepository.findAll()).thenReturn(products);

		when(mapper.toDto(products.get(0))).thenReturn(responseDtos.get(0));
		when(mapper.toDto(products.get(1))).thenReturn(responseDtos.get(1));

		List<ProductResponseDto> actualResponse = productService.getAllProducts();

		assertNotNull(actualResponse);
		assertEquals(2, actualResponse.size());
		assertEquals("Phone", actualResponse.get(0).getName());
		assertEquals("Iphone", actualResponse.get(1).getName());

		verify(productRepository).findAll();
		verify(mapper).toDto(products.get(0));
		verify(mapper).toDto(products.get(1));
	}

	@Test
	public void testUpdateProduct() {

		Long id = 1L;
		ProductRequestDTO dto = new ProductRequestDTO("UpdatedPhone", "Updated Desc", 2000.0, 10);
		Product existingProduct = new Product(id, "Phone", "Old Desc", 1000.0, 5);
		Product updatedProduct = new Product(id, "UpdatedPhone", "Updated Desc", 2000.0, 10);
		ProductResponseDto responseDto = new ProductResponseDto(id, "UpdatedPhone", "Updated Desc", 2000.0, 10);

		when(productRepository.findById(id)).thenReturn(Optional.of(existingProduct));
		when(productRepository.save(existingProduct)).thenReturn(updatedProduct);
		when(mapper.toDto(updatedProduct)).thenReturn(responseDto);

		ProductResponseDto responseDto2 = productService.updateProduct(id, dto);

		assertNotNull(responseDto2);
		assertEquals("UpdatedPhone", responseDto2.getName());
		verify(productRepository).findById(id);
		verify(productRepository).save(existingProduct);
		verify(mapper).toDto(updatedProduct);

	}

	@Test
	public void testDeleteProduct() {
		Long id = 1L;

		Product product = new Product(id, "Phone", "Desc", 1000.0, 5);
		when(productRepository.findById(id)).thenReturn(Optional.of(product));
		boolean result = productService.deleteProduct(id);

		assertTrue(result);
		verify(productRepository).findById(id);
		verify(productRepository).delete(product);

	}

}
