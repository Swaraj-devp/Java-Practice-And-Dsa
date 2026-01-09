package com.nt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.nt.Dto.ProductRequestDTO;
import com.nt.Dto.ProductResponseDTO;
import com.nt.repository.ProductRepositoryImpl;
import com.nt.service.ProductService;

class ProductServiceTest {

	private ProductService productService;

	@BeforeEach
	public void setUp() {

		productService = new ProductService(new ProductRepositoryImpl());
	}

	@ParameterizedTest
	@CsvSource({ "Prod 1, Desc 1, 10, 5", "Prod 2, Desc 2, 20, 10" })
	void testAddProduct(String name, String desc, double price, int quantity) {
		ProductRequestDTO dto = new ProductRequestDTO();
		dto.setName(name);
		dto.setDescription(desc);
		dto.setPrice(price);
		dto.setQuantity(quantity);

		ProductResponseDTO response = productService.addProduct(dto);

		assertNotNull(response);
		assertEquals(name, response.getName());
		assertEquals(desc, response.getDescription());
		assertEquals(price, response.getPrice());
		assertEquals(quantity, response.getQuantity());
	}

	@Test
	public void testUpdateProduct() {

		ProductRequestDTO addDto = new ProductRequestDTO();

		addDto.setName("Old Name");
		addDto.setDescription("Old Description");
		addDto.setPrice(105.5);
		addDto.setQuantity(10);

		ProductResponseDTO added = productService.addProduct(addDto);

		ProductRequestDTO updateDto = new ProductRequestDTO();
		updateDto.setName("New Name");
		updateDto.setDescription("New Desc");
		updateDto.setPrice(150.0);
		updateDto.setQuantity(15);

		ProductResponseDTO updated = productService.updateProduct(added.getId(), updateDto);

		assertEquals("New Name", updated.getName());
		assertEquals("New Desc", updated.getDescription());
		assertEquals(150.0, updated.getPrice());
		assertEquals(15, updated.getQuantity());

	}

	@ParameterizedTest
	@CsvSource({ "Product A, Description A, 100.0, 5", "Product B, Description B, 199.99, 20",
			"Product C, Description C, 250.5, 10" })
	public void testGetProductParameterized(String name, String description, double price, int quantity) {

		ProductRequestDTO dto = new ProductRequestDTO();
		dto.setName(name);
		dto.setDescription(description);
		dto.setPrice(price);
		dto.setQuantity(quantity);

		ProductResponseDTO saved = productService.addProduct(dto);

		ProductResponseDTO fetched = productService.getProduct(saved.getId());

		assertEquals(saved.getId(), fetched.getId());
		assertEquals(name, fetched.getName());
		assertEquals(description, fetched.getDescription());
		assertEquals(price, fetched.getPrice());
		assertEquals(quantity, fetched.getQuantity());
	}

	@Test
	public void testGetAllProducts() {
		ProductRequestDTO p1 = new ProductRequestDTO();
		p1.setName("Prod 1");
		p1.setDescription("Desc 1");
		p1.setPrice(10);
		p1.setQuantity(5);

		ProductRequestDTO p2 = new ProductRequestDTO();
		p2.setName("Prod 2");
		p2.setDescription("Desc 2");
		p2.setPrice(20);
		p2.setQuantity(10);

		ProductResponseDTO prod1 = productService.addProduct(p1);
		ProductResponseDTO prod2 = productService.addProduct(p2);

		List<ProductResponseDTO> list = productService.getAllProducts();

		assertNotNull(list);
		assertEquals(2, list.size());
		assertNotEquals(prod1, prod2);

	}

	@Test
	public void testDeleteProduct() {

		ProductRepositoryImpl productRepository = new ProductRepositoryImpl();
		ProductService productService = new ProductService(productRepository);

		ProductRequestDTO dto = new ProductRequestDTO();
		dto.setName("Test Product");
		dto.setDescription("To be deleted");
		dto.setPrice(99.99);
		dto.setQuantity(10);

		ProductResponseDTO savedProduct = productService.addProduct(dto);
		Long savedId = savedProduct.getId();

		productService.deleteProduct(savedId);

		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			productService.getProduct(savedId);
		});

		assertEquals("Product not found", exception.getMessage());
	}

}
