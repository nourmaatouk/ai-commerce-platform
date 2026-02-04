package org.example.gatewayservice.config;


import org.example.gatewayservice.security.JwtAuthenticationFilter;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    private final JwtAuthenticationFilter filter;

    public GatewayConfig(JwtAuthenticationFilter filter) {
        this.filter = filter;
    }

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()

                //  Auth : PUBLIC (pas de filtre JWT)
                .route("auth-service", r -> r.path("/api/login")
                        .uri("lb://AUTH-SERVICE"))

                //  Product : PROTÉGÉ
                .route("product-service", r -> r.path("/api/products/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://PRODUCT-SERVICE"))

                //  Stock : PROTÉGÉ
                .route("stock-service", r -> r.path("/api/stock/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://STOCK-SERVICE"))

                //  Agent IA : PROTÉGÉ
                .route("agent-ia-service", r -> r.path("/ask")
                        .filters(f -> f.filter(filter))
                        .uri("lb://AGENT-IA-SERVICE"))

                .build();
    }
}