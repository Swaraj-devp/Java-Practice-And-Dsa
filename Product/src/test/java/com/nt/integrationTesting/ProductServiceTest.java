
package com.nt.integrationTesting;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.nt.dto.ProductRequestDTO;
import com.nt.dto.ProductResponseDto;
import com.nt.repository.ProductRepository;
import com.nt.service.ProductService;

@SpringBootTest
class ProductServiceTest {

	@Autowired
	private ProductService productService;

	@Autowired
	private ProductRepository productRepository;

	@BeforeEach
	public void setUp() {
		productRepository.deleteAll();
	}

	@Test
	public void testAddProduct() {
		ProductRequestDTO dto = new ProductRequestDTO("Laptop", "gaming", 50000.0, 1);
		ProductResponseDto responseDto = productService.addProduct(dto);

		assertNotNull(responseDto.getId());
		assertEquals("Laptop", responseDto.getName());
	}

	@Test
	public void testGetProductById() {

		ProductRequestDTO requestDTO = new ProductRequestDTO("Phone", "Smart", 10000.0, 2);

		ProductResponseDto saved = productService.addProduct(requestDTO);

		ProductResponseDto responseDto = productService.getProductById(saved.getId());

		assertNotNull(responseDto);
		assertEquals("Phone", responseDto.getName());

	}

	@Test
	public void testGetAllProduct() {

		productService.addProduct(new ProductRequestDTO("P1", "D1", 100, 1));
		productService.addProduct(new ProductRequestDTO("P2", "D2", 200, 2));

		List<ProductResponseDto> list = productService.getAllProducts();

		assertEquals(2, list.size());
		assertNotNull(list);

	}

	@Test
	public void testUpdateProduct() {

		ProductResponseDto saved = productService.addProduct(new ProductRequestDTO("Old", "Old desc", 100.0, 1));

		ProductRequestDTO update = new ProductRequestDTO("New", "New Desc", 200.0, 5);

		ProductResponseDto updated = productService.updateProduct(saved.getId(), update);

		assertNotNull(updated);
		assertEquals("New", updated.getName());

	}

	@Test
	public void testDeleteProduct() {

		ProductResponseDto saved = productService.addProduct(new ProductRequestDTO("Del", "Del Desc", 111, 1));

		boolean deleted = productService.deleteProduct(saved.getId());

		assertTrue(deleted);

		assertNull(productService.getProductById(saved.getId()));
	}
}
