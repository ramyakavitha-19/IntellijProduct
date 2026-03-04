package com.example.product.service;

import com.example.product.entity.Product;

import java.util.List;

public interface ProductService {

    Product addProduct(Product product);

    List<Product> getAllProducts();

    Product getProductById(Long productId);

    Product updateProduct(Long productId, Product product);

    void deleteProduct(Long productId);
}

