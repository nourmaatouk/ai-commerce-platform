package org.example.productservice.tools;




import lombok.AllArgsConstructor;
import org.example.productservice.entities.Product;
import org.example.productservice.service.ProductService;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class ProductMcpTools {

    private final ProductService service;



    @McpTool(
            name = "getAllProducts",
            description = "Lister tous les produits disponibles"
    )
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    @McpTool(
            name = "getProductByName",
            description = "Obtenir un produit par son nom"

    )
    public Product getProductByName(@McpToolParam(description = "nom du produit")  String name) {
        return service.getProductByName(name);
    }

    @McpTool(
            name = "getProductPrice",
            description = "Obtenir le prix d’un produit"
    )
    public double getProductPrice(@McpToolParam(description = "nom du produit") String name) {
        return service.getPrice(name);
    }
}
