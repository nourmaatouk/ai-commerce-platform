package org.example.stockservice.client;

import org.example.stockservice.dto.ProductDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
        name = "PRODUCT-SERVICE",
        fallback = ProductFallback.class
)
public interface ProductClient {

    @GetMapping("/api/products/{name}")
    ProductDto getProductByName(@PathVariable("name") String name);
}