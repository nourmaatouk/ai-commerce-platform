package org.example.productservice.service;



import org.example.productservice.entities.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product getProductByName(String name);

    double getPrice(String name);
    Product addProduct(Product product);
    Product updateProduct(Product product);
    void deleteProduct(int id);




}
