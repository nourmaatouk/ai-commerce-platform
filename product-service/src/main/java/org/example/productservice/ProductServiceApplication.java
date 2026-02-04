package org.example.productservice;

import org.example.productservice.Repository.ProduitRepository;
import org.example.productservice.entities.Product;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@EnableFeignClients
@SpringBootApplication
public class ProductServiceApplication {


    @Bean
    CommandLineRunner runner(ProduitRepository produitRepository) {
        return args -> {

            if (produitRepository.count() == 0) {
                produitRepository.save(
                        Product.builder()
                                .nom("PC Portable")
                                .description("Ordinateur portable performant pour le travail et les études")
                                .prix(1000)
                                .build()
                );
            }
        };
    }



    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }

}
