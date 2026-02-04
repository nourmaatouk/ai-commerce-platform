package org.example.stockservice.dto;


public record ProductDto(
        int id,
        String nom,
        double prix,
        String description
) {}
