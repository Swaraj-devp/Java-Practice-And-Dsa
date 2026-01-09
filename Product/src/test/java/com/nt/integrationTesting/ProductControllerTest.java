package com.nt.integrationTesting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import javax.transaction.Transactional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nt.dto.ProductRequestDTO;
import com.nt.dto.ProductResponseDto;
import com.nt.entity.Product;
import com.nt.repository.ProductRepository;
import com.nt.service.ProductService;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ProductControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ProductService productService;

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private ProductRepository productRepository;

	@Test
	void testAddProduct() throws Exception {

		ProductRequestDTO request = new ProductRequestDTO("Pen", "Blue gel pen", 50.0, 10);

		String responseJson = mockMvc
				.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request)))
				.andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();

		ProductResponseDto response = objectMapper.readValue(responseJson, ProductResponseDto.class);

		assertEquals("Pen", response.getName());
		assertEquals("Blue gel pen", response.getDescription());
		assertEquals(50.0, response.getPrice());
		assertEquals(10, response.getQuantity());

		Product saved = productRepository.findById(response.getId()).orElseThrow();
		assertEquals("Pen", saved.getName());
	}

	@Test
	public void testGetByProductId() throws Exception {

		Product product = new Product();

		product.setName("Notebook");
		product.setPrice(120.0);
		product = productRepository.save(product);

		mockMvc.perform(get("/api/products/{id}", product.getId()).accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk()).andExpect(jsonPath("$.id").value(product.getId()))
				.andExpect(jsonPath("$.name").value("Notebook")).andExpect(jsonPath("$.price").value(120.0));
	}

	@Test
	public void testGetAllProduct() throws Exception {

		ProductRequestDTO p1 = new ProductRequestDTO("Pen", "Blue ink", 20.0, 5);
		ProductRequestDTO p2 = new ProductRequestDTO("Book", "200 pages", 100.0, 3);

		mockMvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(p1))).andExpect(status().isCreated());

		mockMvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(p2))).andExpect(status().isCreated());

		String json = mockMvc.perform(get("/api/products")).andExpect(status().isOk()).andReturn().getResponse()
				.getContentAsString();

		List<ProductResponseDto> products = objectMapper.readerForListOf(ProductResponseDto.class).readValue(json);

		assertEquals(2, products.size());
		assertEquals("Pen", products.get(0).getName());
		assertEquals("Book", products.get(1).getName());

	}

	@Test
	public void testUpdateProduct() throws Exception {

		ProductRequestDTO original = new ProductRequestDTO("Pencil", "Hb", 10.0, 50);

		String responseJson = mockMvc
				.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(original)))
				.andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();

		ProductResponseDto created = objectMapper.readValue(responseJson, ProductResponseDto.class);

		// Update using DTO
		ProductRequestDTO updated = new ProductRequestDTO("Sketch Pencil", "2B", 15.0, 100);

		mockMvc.perform(put("/api/products/{id}", created.getId()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(updated))).andExpect(status().isOk());

		// Get updated product
		Product updatedProduct = productRepository.findById(created.getId()).orElseThrow();
		assertEquals("Sketch Pencil", updatedProduct.getName());
		assertEquals("2B", updatedProduct.getDescription());
		assertEquals(15.0, updatedProduct.getPrice());
		assertEquals(100, updatedProduct.getQuantity());

	}

	@Test
	public void testDeleteProduct() throws Exception {

		ProductRequestDTO requestDTO = new ProductRequestDTO("Eraser", "small", 5.0, 20);

		String responseJson = mockMvc
				.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(requestDTO)))
				.andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();

		ProductResponseDto created = objectMapper.readValue(responseJson, ProductResponseDto.class);

		mockMvc.perform(delete("/api/products/{id}", created.getId())).andExpect(status().isOk());

		assertFalse(productRepository.existsById(created.getId()));
	}
}
