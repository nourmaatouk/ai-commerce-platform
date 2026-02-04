package org.example.productservice.service;


import lombok.AllArgsConstructor;
import org.example.productservice.Repository.ProduitRepository;
import org.example.productservice.entities.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private ProduitRepository produitRepository;


    @Override
    public List<Product> getAllProducts() {
        return produitRepository.findAll();
    }

    @Override
    public Product getProductByName(String name) {
        return produitRepository.findBynomIgnoreCase(name).orElse(null);
    }

    @Override
    public double getPrice(String name) {
        return getProductByName(name).getPrix();
    }

    @Override
    public Product addProduct(Product product) {
        Optional<Product> existingProduct = produitRepository.findBynomIgnoreCase(product.getNom());
        if (existingProduct.isPresent()) {
            throw new RuntimeException("Un produit avec ce nom existe déjà !");
        }
        return produitRepository.save(product);
    }

    @Override
    public Product updateProduct(Product product) {
        // Vérifier que le produit à mettre à jour existe en base
        Product existing = produitRepository.findById(product.getId())
                .orElseThrow(() -> new RuntimeException(
                        "Le produit avec l'ID " + product.getId() + " n'existe pas !"
                ));

        // Vérifier qu'aucun autre produit n'a le même nom (case-insensitive)
        Optional<Product> productWithSameName = produitRepository.findBynomIgnoreCase(product.getNom());
        if (productWithSameName.isPresent() && !productWithSameName.get().equals(existing)) {
            throw new RuntimeException("Un produit avec ce nom existe déjà !");
        }

        // Mettre à jour les champs autorisés
        existing.setNom(product.getNom());
        existing.setDescription(product.getDescription());
        existing.setPrix(product.getPrix());

        // Sauvegarder l'entité mise à jour
        return produitRepository.save(existing);
    }


    @Override
    public void deleteProduct(int id) {
        produitRepository.deleteById(id);


    }
}
