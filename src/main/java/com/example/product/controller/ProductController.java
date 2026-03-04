package com.example.product.controller;

import com.example.product.entity.Product;
import com.example.product.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // POST - Add Product
    @PostMapping
    public Product addProduct(@Valid @RequestBody Product product) {
        return productService.addProduct(product);
    }

    // GET - All Products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // GET - Product by ID
    @GetMapping("/{productId}")
    public Product getProductById(@PathVariable Long productId) {
        return productService.getProductById(productId);
    }

    // PUT - Update Product
    @PutMapping("/{productId}")
    public Product updateProduct(
            @PathVariable Long productId,
            @Valid @RequestBody Product product) {

        return productService.updateProduct(productId, product);
    }

    // DELETE - Delete Product
    @DeleteMapping("/{productId}")
    public String deleteProduct(@PathVariable Long productId) {

        productService.deleteProduct(productId);
        return "Product deleted successfully";
    }
}

