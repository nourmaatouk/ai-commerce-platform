package org.example.stockservice;

import org.example.stockservice.entities.StockItem;
import org.example.stockservice.repository.StockRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@EnableFeignClients
@SpringBootApplication
public class StockServiceApplication {

    @Bean
    CommandLineRunner stockRunner(StockRepository stockRepository) {
        return args -> {

            if (stockRepository.count() == 0) {
                stockRepository.save(
                        StockItem.builder()
                                .productName("PC Portable")
                                .quantity(5)
                                .build()
                );
            }
        };
    }

    public static void main(String[] args) {
        SpringApplication.run(StockServiceApplication.class, args);
    }

}
