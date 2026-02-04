package org.example.stockservice.tools;


import lombok.AllArgsConstructor;
import org.example.stockservice.dto.OutOfStockProductDto;
import org.example.stockservice.dto.StockCheckResponse;
import org.example.stockservice.entities.StockItem;
import org.example.stockservice.service.StockService;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class StockTools {
    private final StockService stockService;
    @McpTool(
            name = "checkStock",
            description = "Vérifier la disponibilité d’un produit (stock + vérification produit via Product Service)"
    )
    public StockCheckResponse checkStock(
            @McpToolParam(description = "nom du produit") String name
    ) {
        return stockService.checkStock(name);
    }

    @McpTool(
            name = "getOutOfStockProducts",
            description = "Lister les produits en rupture de stock"
    )
    public List<OutOfStockProductDto> getOutOfStockProducts() {
        List<StockItem> items = stockService.getOutOfStockProducts();
        return items.stream()
                .map(i -> new OutOfStockProductDto(i.getProductName(), "OUT_OF_STOCK"))
                .toList();
    }
}
