package org.example.productservice.controller;


import lombok.AllArgsConstructor;
import org.example.productservice.entities.Product;
import org.example.productservice.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;


    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{name}")
    public Product byName(@PathVariable String name) {
        return productService.getProductByName(name);
    }
    @PostMapping("/create")
    public Product createProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }
    @DeleteMapping("/delete")
    public void deleteProduct(@RequestBody Product product) {
        productService.deleteProduct(product.getId());
    }


}
