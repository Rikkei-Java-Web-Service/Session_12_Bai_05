package com.rikkei.bai5.service;

import com.rikkei.bai5.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();
    private long idCounter = 1;

    public List<Product> getAll() {
        return products;
    }

    public Product getById(Long id) {
        return products.stream().filter(p -> p.getId().equals(id)).findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product save(Product product) {
        product.setId(idCounter++);
        products.add(product);
        return product;
    }

    public boolean delete(Long id) {
        Product existing = getById(id);
        return products.remove(existing);
    }
}
