package com.nt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.nt.entity.Product;
import com.nt.repository.ProductRepositoryImpl;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

class ProductRepositoryImplTest {

	private ProductRepositoryImpl repository;

	@BeforeEach
	public void setUp() {
		repository = new ProductRepositoryImpl();
	}

	@Test
	public void testSaveProduct() {

		Product product = new Product(null, "Unit test", "Unit test Desc", 10.0, 10);

		Product saved = repository.save(product);

		assertNotNull(saved.getId(), "ID Should be Genrated");
		assertEquals("Unit test", saved.getName());
	}

	@Test
	public void testFindById() {

		Product product = new Product(null, "Find me", "Testing Find by id", 50.0, 5);
		Product saved = repository.save(product);

		Optional<Product> found = repository.findById(saved.getId());

		assertTrue(found.isPresent());
		assertEquals("Find me", found.get().getName());

	}

	@Test
	public void testFindByProductName() {
		Product product = new Product(null, "Find", "Testing Find by name", 50.0, 5);
		Product saved = repository.save(product);

		Optional<Product> found = repository.findByProductName(saved.getName());

		assertTrue(found.isPresent(), "Product should be found by name");
		assertEquals("Find", found.get().getName());
	}

	@Test
	public void testFindAll() {

		repository.save(new Product(null, "Prod1", "Prod1 Desc", 10.0, 10));
		repository.save(new Product(null, "Prod2", "Prod2 Desc", 10.0, 10));

		List<Product> all = repository.findAll();

		assertEquals(2, all.size());

	}

	@Test
	public void testDelete() {

		Product saved = repository.save(new Product(null, "ToDelete", "Desc", 15.0, 3));
		Long id = saved.getId();

		repository.deleteById(id);

		Optional<Product> afterDelete = repository.findById(id);

		assertFalse(afterDelete.isPresent(), "Product Should be Deleted");
	}
}
