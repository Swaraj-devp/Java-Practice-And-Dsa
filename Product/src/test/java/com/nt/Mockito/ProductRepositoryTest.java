package com.nt.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.nt.entity.Product;
import com.nt.repository.ProductRepository;

@ExtendWith(MockitoExtension.class)
class ProductRepositoryTest {

	@Mock
	private ProductRepository productRepository;

	private Product product;

	@BeforeEach
	void setUp() {

		product = new Product();
		product.setId(1L);
		product.setName("Phone");
		product.setDescription("Phone Desc");
		product.setPrice(1200.0);
		product.setQuantity(10);
	}

	@Test
    public void testSaveProduct() {
       
        when(productRepository.save(product)).thenReturn(product);

       
        Product savedProduct = productRepository.save(product);

        
        assertNotNull(savedProduct);
        assertEquals("Phone", savedProduct.getName());

      
        verify(productRepository, times(1)).save(product);
    }

	@Test
	public void testFindById() {
		
		when(productRepository.findById(1L)).thenReturn(Optional.of(product));
		Optional<Product> found = productRepository.findById(1L);
		
		assertTrue(found.isPresent());
		
		assertEquals("Phone", found.get().getName());
		
		verify(productRepository).findById(1L);
		
	}

	@Test
	void testFindAll() {
		Product p1 = new Product(1L, "A", "Desc A", 100, 1);
		Product p2 = new Product(2L, "B", "Desc B", 200, 2);

		when(productRepository.findAll()).thenReturn(Arrays.asList(p1, p2));

		List<Product> products = productRepository.findAll();

		assertEquals(2, products.size());
		verify(productRepository).findAll();
	}

	@Test
	void testDelete() {
		doNothing().when(productRepository).deleteById(1L);

		productRepository.deleteById(1L);

		verify(productRepository).deleteById(1L);
	}

}
