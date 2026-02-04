package org.example.productservice.Repository;



import org.example.productservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProduitRepository extends JpaRepository<Product, Integer> {


    Optional<Product> findBynomIgnoreCase(String nom);


}
