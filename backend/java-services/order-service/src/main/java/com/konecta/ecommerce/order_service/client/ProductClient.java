package com.konecta.ecommerce.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.konecta.ecommerce.order_service.dto.ProductResponse;

@FeignClient(value = "product", url = "http://localhost:8080")
public interface ProductClient {
  @GetMapping("/api/product/{id}")
  ProductResponse getProductById(@PathVariable("id") Integer id);
}
