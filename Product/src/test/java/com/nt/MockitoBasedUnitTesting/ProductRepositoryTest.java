package com.nt.MockitoBasedUnitTesting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
	void testSaveProduct() {
		Product product = new Product();
		product.setName("Phone");
		product.setDescription("Smartphone");
		product.setPrice(1000.0);
		product.setQuantity(5);

		Product saved = productRepository.save(product);

		assertNotNull(saved.getId());
		assertEquals("Phone", saved.getName());
	}

	@Test
	void testFindById() {
		Product product = new Product();
		product.setName("Laptop");
		product.setDescription("Gaming Laptop");
		product.setPrice(1500.0);
		product.setQuantity(2);

		Product saved = productRepository.save(product);

		Optional<Product> result = productRepository.findById(saved.getId());

		assertTrue(result.isPresent());
		assertEquals("Laptop", result.get().getName());
	}

	@Test
	void testFindAll() {
		productRepository.save(new Product(1L, "A", "Desc A", 100, 1));
		productRepository.save(new Product(2L, "B", "Desc B", 200, 2));

		List<Product> all = productRepository.findAll();

		assertEquals(2, all.size());
	}

	@Test
	void testDelete() {
		Product product = new Product(3L, "DeleteMe", "To be deleted", 99, 1);
		Product saved = productRepository.save(product);

		productRepository.deleteById(saved.getId());

		Optional<Product> result = productRepository.findById(saved.getId());

		assertFalse(result.isPresent());
	}
}
