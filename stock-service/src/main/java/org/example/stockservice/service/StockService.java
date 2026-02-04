package org.example.stockservice.service;


import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.stockservice.client.ProductClient;
import org.example.stockservice.dto.ProductDto;
import org.example.stockservice.dto.StockCheckResponse;
import org.example.stockservice.entities.StockItem;
import org.example.stockservice.repository.StockRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@AllArgsConstructor
public class StockService {

    private final StockRepository stockRepository;
    private final ProductClient productClient;

    /**
     * Vérifier le stock d’un produit
     * Appelle Product Service avant toute vérification
     */
    @CircuitBreaker(name = "productServiceCB", fallbackMethod = "productServiceDown")
    public StockCheckResponse checkStock(String productName) {

        // 1️⃣ Vérifier existence produit (via Product Service)
        ProductDto product = productClient.getProductByName(productName);

        if (product == null) {
            // Fallback Feign ou produit introuvable
            return new StockCheckResponse(
                    productName,
                    false,
                    0,
                    false,
                    "Service Produits indisponible, impossible de vérifier le stock."
            );
        }

        // 2️⃣ Vérifier le stock local
        StockItem item = stockRepository.findByProductName(productName)
                .orElse(StockItem.builder()
                        .productName(productName)
                        .quantity(0)
                        .build());

        boolean inStock = item.getQuantity() > 0;

        return new StockCheckResponse(
                productName,
                true,
                item.getQuantity(),
                inStock,
                inStock ? "Produit disponible." : "Produit en rupture."
        );
    }

    /**
     * Fallback déclenché par Circuit Breaker
     */
    public StockCheckResponse productServiceDown(String productName, Throwable ex) {
        return new StockCheckResponse(
                productName,
                false,
                0,
                false,
                "Service Produits indisponible, impossible de vérifier le stock."
        );
    }

    /**
     * Produits en rupture
     */
    public List<StockItem> getOutOfStockProducts() {
        return stockRepository.findByQuantity(0);
    }
    public StockItem addStock(StockItem stockItem) {
        // Vérifie si le produit existe déjà
        StockItem existing = stockRepository.findByProductName(stockItem.getProductName())
                .orElse(null);

        if (existing != null) {
            // Si existe, on augmente la quantité
            existing.setQuantity(existing.getQuantity() + stockItem.getQuantity());
            return stockRepository.save(existing);
        }

        // Sinon on ajoute un nouveau produit
        return stockRepository.save(stockItem);
    }

    public StockItem updateStock(String productName, int quantity) {
        return stockRepository.save(stockRepository.findByProductName(productName).orElse(null));
    }
    public List<StockItem> getAllStocks() {
        return stockRepository.findAll();
    }
    public void deleteStock(String productName) {
        stockRepository.delete(stockRepository.findByProductName(productName).orElse(null));
    }


}