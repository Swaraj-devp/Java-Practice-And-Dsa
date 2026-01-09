package com.nt.Stubbing;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.nt.Repository.ProductRepository;
import com.nt.dto.ProductRequestDTO;
import com.nt.mapper.ProductMapper;
import com.nt.service.ProductService;


@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductService productService;

//    @Test
//    public void testAddProduct_stubPrivateValidateMethod() throws Exception {
//        ProductRequestDTO requestDTO = new ProductRequestDTO("Laptop");
//        Product product = new Product(1L, "Laptop");
//        ProductResponseDTO responseDTO = new ProductResponseDTO(1L, "Laptop");
//
//        new Expectations(productService) {{
//            Deencapsulation.invoke(productService, "validate", requestDTO);
//            result = null;
//
//            productMapper.toEntity(requestDTO); result = product;
//            productRepository.save(product); result = product;
//            productMapper.toDto(product); result = responseDTO;
//        }};
//
//        ProductResponseDTO result = productService.addProduct(requestDTO);
//
//        assertNotNull(result);
//        assertEquals("Laptop", result.getName());
//        assertEquals(1L, result.getId());
//    }
    
    
//    @Test
//    public void testAddProduct_spyAndStubPrivateMethod() throws Exception {
//        // 🔹 Create spy on service
//        ProductService spyService = Mockito.spy(productService);
//
//        // 🔹 Stub private method `validate()` using Reflection
//        Method validateMethod = ProductService.class.getDeclaredMethod("validate", ProductRequestDTO.class);
//        validateMethod.setAccessible(true);
//
//        // 🔹 Override validate method to do nothing
//        doAnswer(invocation -> null)
//            .when(spyService)
//            .getClass()
//            .getDeclaredMethod("validate", ProductRequestDTO.class)
//            .invoke(any(ProductRequestDTO.class));
//
//        // Prepare data
//        ProductRequestDTO requestDTO = new ProductRequestDTO("Laptop");
//        Product product = new Product(1L, "Laptop");
//        ProductResponseDTO responseDTO = new ProductResponseDTO(1L, "Laptop");
//
//        when(productMapper.toEntity(requestDTO)).thenReturn(product);
//        when(productRepository.save(product)).thenReturn(product);
//        when(productMapper.toDto(product)).thenReturn(responseDTO);
//
//        // 🔹 Call public method which internally calls private validate
//        ProductResponseDTO result = spyService.addProduct(requestDTO);
//
//        // 🔹 Assert
//        assertNotNull(result);
//        assertEquals("Laptop", result.getName());
//        assertEquals(1L, result.getId());
//    }
    
    
//    @Test
//    public void testPrivateValidateMethod() throws Exception {
//        ProductService realService = new ProductService(productRepository, productMapper); // not a mock or spy
//        ProductRequestDTO dto = new ProductRequestDTO();
//        dto.setName(null);
//
//        Method method = ProductService.class.getDeclaredMethod("validate", ProductRequestDTO.class);
//        method.setAccessible(true); // Allow access to private method
//
////        assertDoesNotThrow(() -> method.invoke(realService, dto)); // ✅ Checks that no exception is thrown
//        assertThrows(IllegalArgumentException.class, () -> {
//            method.invoke(productService, dto);
//        });
//    	}
    
    
    @Test
    public void testValidatePrivateMethod_throwsIllegalArgumentException() throws Exception {
        ProductService productService = new ProductService(productRepository, productMapper);
        ProductRequestDTO invalidDto = new ProductRequestDTO(""); // Invalid name

        Method method = ProductService.class.getDeclaredMethod("validate", ProductRequestDTO.class);
        method.setAccessible(true);

        // When
        InvocationTargetException thrown = assertThrows(InvocationTargetException.class, () -> {
            method.invoke(productService, invalidDto);
        });
        
		/*
		  When you use reflection (method.invoke()), any exception thrown by the
		  underlying method gets wrapped in an InvocationTargetException.
		 */
        
        
        // Then: check the real cause
        Throwable actualException = thrown.getCause();
        assertEquals(IllegalArgumentException.class, actualException.getClass());
        assertEquals("Product name must not be empty", actualException.getMessage());
    }
    
    @Test
    public void testPrivateStaticMethod_formatProductName() throws Exception {
        Method method = ProductService.class.getDeclaredMethod("formatProductName", String.class);
        method.setAccessible(true);

        String result = (String) method.invoke(null, "  apple  ");
        assertEquals("APPLE", result);
    }
    
    @Test
    public void testPrivateFinalMethod() throws Exception {
        Method method = ProductService.class.getDeclaredMethod("buildProductCode", String.class);
        method.setAccessible(true);

        String code = (String) method.invoke(productService, "laptop");
        assertEquals("PROD-LAPTOP", code);
    }

    
}
