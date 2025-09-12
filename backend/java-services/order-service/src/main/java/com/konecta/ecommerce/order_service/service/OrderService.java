package com.konecta.ecommerce.order_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.konecta.ecommerce.order_service.client.ProductClient;
import com.konecta.ecommerce.order_service.dto.OrderRequest;
import com.konecta.ecommerce.order_service.dto.ProductResponse;
import com.konecta.ecommerce.order_service.model.Order;
import com.konecta.ecommerce.order_service.model.OrderItem;
import com.konecta.ecommerce.order_service.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

  private final OrderRepository orderRepository;
  private final ProductClient productClient;

  public Order placeOrder(OrderRequest orderRequest) {
    Order order = Order.builder()
        .userId(orderRequest.userId())
        .orderDate(java.time.LocalDateTime.now())
        .status("PLACED")
        .build();

    var orderItems = orderRequest.orderItems().stream().map(item -> {
      ProductResponse product = productClient.getProductById(item.productId());
      System.out.println("Fetched product: " + product);

      if (product.stock() == null || product.stock() < item.quantity()) {
        throw new RuntimeException("Product with id " + item.productId() + " is out of stock or insufficient stock.");
      }

      return OrderItem.builder()
          .productId(item.productId())
          .quantity(item.quantity())
          .price(product.price())
          .order(order)
          .build();
    }).toList();

    var totalAmount = orderItems.stream()
        .map(oi -> oi.getPrice().multiply(java.math.BigDecimal.valueOf(oi.getQuantity())))
        .reduce(java.math.BigDecimal.ZERO, java.math.BigDecimal::add);

    order.setOrderItems(orderItems);
    order.setTotalAmount(totalAmount);

    orderRepository.save(order);
    return order;
  }

  public List<Order> getAllOrders() {
    return orderRepository.findAll();
  }
}
