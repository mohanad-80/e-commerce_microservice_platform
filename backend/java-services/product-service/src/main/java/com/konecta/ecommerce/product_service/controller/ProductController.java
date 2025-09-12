package com.konecta.ecommerce.product_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.konecta.ecommerce.product_service.dto.ProductRequest;
import com.konecta.ecommerce.product_service.dto.ProductResponse;
import com.konecta.ecommerce.product_service.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {

  private final ProductService productService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ProductResponse createProduct(@RequestBody ProductRequest productRequest) {
    return productService.createProduct(productRequest);
  }

  @GetMapping
  @ResponseStatus(HttpStatus.OK)
  public List<ProductResponse> getAllProducts() {
    return productService.getAllProducts();
  }

  @GetMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ProductResponse getProductById(@PathVariable Integer id) {
    return productService.getProductById(id);
  }

  @GetMapping("/{id}/has-stock")
  @ResponseStatus(HttpStatus.OK)
  public boolean hasProductStock(
      @PathVariable Integer id,
      @RequestParam Integer quantity
  ) {
      ProductResponse product = productService.getProductById(id);
      return product != null && product.stock() != null && product.stock() >= quantity;
  }

}
