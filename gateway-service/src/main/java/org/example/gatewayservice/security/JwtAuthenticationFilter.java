package org.example.gatewayservice.security;

import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;


@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements GatewayFilter {

    private final JwtUtil jwtUtil;
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();

        // ✅ Public endpoints
        if (isPublicRoute(path)) {
            return chain.filter(exchange);
        }

        // ✅ Check header
        String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return unauthorized(exchange);
        }

        String token = authHeader.substring(7);

        // ✅ Validate token
        try {
            jwtUtil.validateToken(token);
        } catch (Exception e) {
            return unauthorized(exchange);
        }

        // ✅ Extract roles from token
        List<String> roles = jwtUtil.extractRoles(token);

        // Check for both formats: with and without ROLE_ prefix
        boolean isAdmin = roles.stream().anyMatch(r ->
                r.equals("ADMIN") || r.equals("ROLE_ADMIN"));
        boolean isUser = roles.stream().anyMatch(r ->
                r.equals("USER") || r.equals("ROLE_USER"));

        System.out.println("DEBUG - Path: " + path);
        System.out.println("DEBUG - Roles: " + roles);
        System.out.println("DEBUG - isAdmin: " + isAdmin + ", isUser: " + isUser);


        if (path.startsWith("/api/products") || path.startsWith("/api/stock")) {
            if (isAdmin || isUser) {


                return chain.filter(exchange);
            }
            return forbidden(exchange);
        }

        // ✅ For ask endpoint
        if (path.startsWith("/ask")) {
            if (isUser || isAdmin) {
                return chain.filter(exchange);
            }
            return forbidden(exchange);
        }

        return chain.filter(exchange);
    }
    private boolean isPublicRoute(String path) {
        return path.equals("/api/login") ||
                path.startsWith("/api/auth/") ||  // AJOUTÉ
                path.startsWith("/actuator") ||
                path.contains("/mcp/") ||
                path.startsWith("/swagger-ui") ||
                path.startsWith("/v3/api-docs");
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(HttpStatus.UNAUTHORIZED);
        return response.setComplete();
    }

    private Mono<Void> forbidden(ServerWebExchange exchange) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(HttpStatus.FORBIDDEN);
        return response.setComplete();
    }
}