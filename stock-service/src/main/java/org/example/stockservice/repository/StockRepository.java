package org.example.stockservice.repository;

import org.example.stockservice.entities.StockItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StockRepository extends JpaRepository<StockItem, Integer> {
    Optional<StockItem> findByProductName(String productName);
    List<StockItem> findByQuantity(int quantity);
}