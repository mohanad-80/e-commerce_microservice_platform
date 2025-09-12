package com.konecta.ecommerce.order_service.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.core.ParameterizedTypeReference;
import java.util.Map;

@Service
public class CartClient {
    private final WebClient webClient = WebClient.create("http://localhost:8082");

    public Map<String, Integer> getCart(String userId) {
        return webClient.get()
            .uri(uriBuilder -> uriBuilder.path("/api/cart").queryParam("userId", userId).build())
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<Map<String, Integer>>() {})
            .block();
    }

    public void setCartExpiration(String userId, int hours) {
        webClient.post()
            .uri(uriBuilder -> uriBuilder
                .path("/api/cart/expire")
                .queryParam("userId", userId)
                .queryParam("hours", hours)
                .build())
            .retrieve()
            .bodyToMono(Void.class)
            .block();
    }
}
