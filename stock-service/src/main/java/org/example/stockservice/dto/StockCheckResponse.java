package org.example.stockservice.dto;


public record StockCheckResponse(String productName,
                                 boolean productExists,
                                 int availableQuantity,
                                 boolean inStock,
                                 String message) {
}
