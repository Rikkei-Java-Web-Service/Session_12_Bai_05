package com.rikkei.bai5.service;

import com.rikkei.bai5.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService();
        productService.save(new Product(null, "Test Product", 10.0, 5));
    }

    @Test
    void getAll_ReturnsNonEmpty() {
        List<Product> products = productService.getAll();
        assertFalse(products.isEmpty());
    }

    @Test
    void getById_Found() {
        Product product = productService.getById(1L);
        assertNotNull(product);
        assertEquals(1L, product.getId());
    }

    @Test
    void getById_NotFound_ThrowsException() {
        assertThrows(RuntimeException.class, () -> productService.getById(99L));
    }

    @Test
    void addProduct_Success() {
        Product newProduct = new Product(null, "New", 20.0, 2);
        Product saved = productService.save(newProduct);
        assertNotNull(saved.getId());
    }

    @Test
    void deleteProduct_Success() {
        int initialSize = productService.getAll().size();
        boolean deleted = productService.delete(1L);
        assertTrue(deleted);
        assertEquals(initialSize - 1, productService.getAll().size());
    }
}
