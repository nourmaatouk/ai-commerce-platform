package org.example.agentiaservice.dto;

public record StockCheckResponse(String productName,
                                 boolean productExists,
                                 int availableQuantity,
                                 boolean inStock,
                                 String message) {
}
