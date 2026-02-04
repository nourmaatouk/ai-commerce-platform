package org.example.stockservice.client;


import org.example.stockservice.dto.ProductDto;
import org.springframework.stereotype.Component;

@Component
public class ProductFallback implements ProductClient {

    @Override
    public ProductDto getProductByName(String name) {



        return null;
    }
}