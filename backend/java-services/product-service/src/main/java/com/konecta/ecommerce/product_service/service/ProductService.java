package com.konecta.ecommerce.product_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.konecta.ecommerce.product_service.dto.ProductRequest;
import com.konecta.ecommerce.product_service.dto.ProductResponse;
import com.konecta.ecommerce.product_service.model.Product;
import com.konecta.ecommerce.product_service.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

  private final ProductRepository productRepository;

  public ProductResponse createProduct(ProductRequest productRequest) {
    Product product = Product.builder()
        .name(productRequest.name())
        .description(productRequest.description())
        .price(productRequest.price())
        .stock(productRequest.stock())
        .build();

    productRepository.save(product);
    System.out.println("Product is saved successfully");
    return new ProductResponse(product.getId(), product.getName(),
        product.getDescription(), product.getPrice(), product.getStock());
  }

  public List<ProductResponse> getAllProducts() {
    List<Product> products = productRepository.findAll();

    return products.stream().map(product -> new ProductResponse(product.getId(), product.getName(),
        product.getDescription(), product.getPrice(), product.getStock())).toList();
  }

  public ProductResponse getProductById(Integer id) {
    Product product = productRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    return new ProductResponse(product.getId(), product.getName(),
        product.getDescription(), product.getPrice(), product.getStock());
  }
}
