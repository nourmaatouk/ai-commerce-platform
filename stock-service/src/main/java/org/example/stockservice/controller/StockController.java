package org.example.stockservice.controller;


import lombok.RequiredArgsConstructor;
import org.example.stockservice.dto.OutOfStockProductDto;
import org.example.stockservice.dto.StockCheckResponse;
import org.example.stockservice.entities.StockItem;
import org.example.stockservice.service.StockService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @GetMapping("/check")
    public StockCheckResponse check(@RequestParam String name) {
        return stockService.checkStock(name);
    }

    @GetMapping("/out")
    public List<OutOfStockProductDto> out() {
        return stockService.getOutOfStockProducts()
                .stream()
                .map(i -> new OutOfStockProductDto(i.getProductName(), "OUT_OF_STOCK"))
                .toList();
    }
    @PostMapping("/add")
    public StockItem addStock(@RequestBody StockItem StockItem) {
        return stockService.addStock(StockItem);
    }


    @GetMapping
    public List<StockItem> getStock() {
        return stockService.getAllStocks();
    }
    @DeleteMapping("/delete")
    public void deleteStock(@RequestBody String name) {
        stockService.deleteStock(name);
    }

}