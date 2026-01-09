package com.nt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import com.nt.Dto.ProductRequestDTO;
import com.nt.Dto.ProductResponseDTO;
import com.nt.controller.ProductController;
import com.nt.repository.ProductRepositoryImpl;
import com.nt.service.ProductService;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class ProductControllerTest {

	private ProductController controller;

	@BeforeEach
	public void setUp() {

		ProductService service = new ProductService(new ProductRepositoryImpl());
		controller = new ProductController();
		controller.setProductService(service); 

	}

	@Test
	public void testAddProduct() {

		ProductRequestDTO dto = new ProductRequestDTO("Product1", "Desc1", 100.0, 10);

		ResponseEntity<ProductResponseDTO> response = controller.addProduct(dto);

		assertNotNull(response.getBody().getId());
		assertEquals(200, response.getStatusCodeValue());
		assertEquals("Product1", response.getBody().getName());
		assertEquals("Desc1", response.getBody().getDescription());
	}

	@Test
	public void testUpdateProduct() {
		ProductRequestDTO dto = new ProductRequestDTO("Old Name", "Old Desc", 25.0, 2);
		ProductResponseDTO saved = controller.addProduct(dto).getBody();

		ProductRequestDTO updatedDto = new ProductRequestDTO("New Name", "New Desc", 30.0, 3);
		ResponseEntity<ProductResponseDTO> response = controller.updateProduct(saved.getId(), updatedDto);

		assertEquals(200, response.getStatusCodeValue());
		assertEquals("New Name", response.getBody().getName());
	}

	@Test
	public void testGetProduct() {

		ProductRequestDTO dto = new ProductRequestDTO("Product1", "Desc1", 100.0, 10);

		ResponseEntity<ProductResponseDTO> saved = controller.addProduct(dto);

		ResponseEntity<ProductResponseDTO> resEntity = controller.getProduct(saved.getBody().getId());

		assertEquals(200, resEntity.getStatusCodeValue());
		assertEquals("Product1", resEntity.getBody().getName());
		assertNotNull(resEntity);

	}

	@Test
	public void testGeAllProduct() {

		controller.addProduct(new ProductRequestDTO("P1", "D1", 1.0, 1));
		controller.addProduct(new ProductRequestDTO("P2", "D2", 2.0, 2));

		ResponseEntity<List<ProductResponseDTO>> response = controller.getAllProducts();

		assertEquals(200, response.getStatusCodeValue());
		assertEquals(2, response.getBody().size());
		assertNotNull(response);

	}
	
	   @Test
	    public void testDeleteProduct() {
	        ProductRequestDTO dto = new ProductRequestDTO("To Delete", "Temp", 10.0, 1);
	        ProductResponseDTO saved = controller.addProduct(dto).getBody();

	        ResponseEntity<Void> response = controller.deleteProduct(saved.getId());

	        assertEquals(204, response.getStatusCodeValue()); // 204 No Content
	    }

}
