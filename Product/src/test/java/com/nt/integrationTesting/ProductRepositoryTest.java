package com.nt.integrationTesting;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.nt.entity.Product;
import com.nt.repository.ProductRepository;

@DataJpaTest
class ProductRepositoryTest {

	@Autowired
	private ProductRepository productRepository;

	@Test
	public void testsaveProduct() {

		Product product = new Product(2, "Test", "Test Desc", 100, 5);

		Product saved = productRepository.save(product);

		assertNotNull(saved.getId());
	}

	@Test
	public void testFindById() {

		Product product = new Product(0, "Test", "Test desc", 100.0, 5);

		Product saved = productRepository.save(product);

		Optional<Product> result = productRepository.findById(saved.getId());

		assertTrue(result.isPresent());
		assertEquals("Test", result.get().getName());
	}

	@Test
	public void testFindAll() {

		productRepository.save(new Product(0, "A", "Desc", 10.0, 1));
		productRepository.save(new Product(0, "B", "Desc", 20.0, 2));

		List<Product> list = productRepository.findAll();

		assertEquals(2, list.size());
		assertNotNull(list);

	}

	@Test
	public void testDelete() {

		Product product = productRepository.save(new Product(0, "ToDelete", "Desc", 20.0, 3));
		productRepository.delete(product);
		assertFalse(productRepository.findById(product.getId()).isPresent());
	}
	
	@Test
	public void updateTest() {
		
		Product saved = productRepository.save(new Product(0, "Old", "Old Desc", 5.0, 1));
		saved.setName("Updated");
		saved.setDescription("Updated Description");
		saved.setPrice(10.0);
		productRepository.save(saved);
		
		Product updated = productRepository.findById(saved.getId()).get();
		assertEquals("Updated", updated.getName());
		assertEquals("Updated Description", updated.getDescription());
		assertEquals(10.0, updated.getPrice());
	}

}
