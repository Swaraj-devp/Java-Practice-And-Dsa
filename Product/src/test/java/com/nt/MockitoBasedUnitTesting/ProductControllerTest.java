package com.nt.MockitoBasedUnitTesting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any; 
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nt.controller.ProductController;
import com.nt.dto.ProductRequestDTO;
import com.nt.dto.ProductResponseDto;
import com.nt.service.ProductService;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private ProductService productService;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	public void testAddProduct() throws Exception {
		ProductRequestDTO request = new ProductRequestDTO("Phone", "Smartphone", 1000.0, 5);
		ProductResponseDto responseDto = new ProductResponseDto(1L, "Phone", "Smartphone", 1000.0, 5);

		when(productService.addProduct(any())).thenReturn(responseDto);

		mockMvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(request))).andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").value(1L)).andExpect(jsonPath("$.name").value("Phone"));

		assertEquals("Phone", responseDto.getName());
		assertEquals("Smartphone", responseDto.getDescription());
		assertEquals(1000.0, responseDto.getPrice());
		verify(productService).addProduct(any());
	}

	@Test
    public void testGetProduct_WhenNotFound()throws Exception{
    	 
    	when(productService.getProductById(99L)).thenReturn(null);
    	
    	mockMvc.perform(get("/api/products/99"))
    	.andExpect(status().isNotFound());
    	
    	verify(productService).getProductById(99L);
    }

	@Test
	public void testGetProductById() throws Exception {

		Long id = 1L;

		ProductResponseDto responseDto = new ProductResponseDto(id, "Watch", "Watch Desc", 1200, 10);

		when(productService.getProductById(id)).thenReturn(responseDto);

		mockMvc.perform(get("/api/products/{id}", id)).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(id))
				.andExpect(jsonPath("$.name").value("Watch"));
	}

	@Test
	public void testGetAllProducts() throws Exception {

		ProductResponseDto product1 = new ProductResponseDto(1L, "Iphone", "IphoneDesc", 120000, 1);
		ProductResponseDto product2 = new ProductResponseDto(2L, "Andriod", "AndroidDesc", 110000, 1);

		List<ProductResponseDto> responseDtos = Arrays.asList(product1, product2);

		when(productService.getAllProducts()).thenReturn(responseDtos);

		mockMvc.perform(get("/api/products")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(2))
				.andExpect(jsonPath("$[0].name").value("Iphone")).andExpect(jsonPath("$[1].name").value("Andriod"));
	}

	@Test
	public void testUpdatedProducts() throws Exception {
		Long id = 1L;

		ProductRequestDTO requestDTO = new ProductRequestDTO("Updated", "Updated Product", 120.0, 10);
		ProductResponseDto responseDto = new ProductResponseDto(id, "Updated", "Updated Product", 120.0, 10);

		when(productService.updateProduct(id, requestDTO)).thenReturn(responseDto);

		mockMvc.perform(put("/api/products/{id}", id)
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(requestDTO)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.name").value("Updated"))
				.andExpect(jsonPath("$.price").value(120.0));
	}
	
	
	@Test
	public void testDeleteProduct()throws Exception{
		
		Long  id = 1L;
		
		when(productService.deleteProduct(id)).thenReturn(true);
		
		mockMvc.perform(delete("/api/products/{id}",id ))
		.andExpect(status().isNoContent());
	}
}
