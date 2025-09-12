package com.konecta.ecommerce.order_service.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.konecta.ecommerce.order_service.client.ProductClient;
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
  private final CartClient cartClient;

  public Order placeOrder(Integer userId) {
    Map<String, Integer> cart = cartClient.getCart(userId.toString());

    if (cart == null || cart.isEmpty()) {
      throw new RuntimeException("Cart is empty. Cannot place order.");
    }

    List<OrderItem> orderItems = new ArrayList<>();
    BigDecimal total = BigDecimal.ZERO;

    for (Map.Entry<String, Integer> entry : cart.entrySet()) {
      Integer productId = Integer.valueOf(entry.getKey());
      Integer quantity = entry.getValue();

      ProductResponse product = productClient.getProductById(productId);

      OrderItem item = OrderItem.builder()
          .productId(productId)
          .quantity(quantity)
          .price(product.price())
          .build();

      orderItems.add(item);
      total = total.add(product.price().multiply(BigDecimal.valueOf(quantity)));
    }

    Order order = Order.builder()
        .userId(userId)
        .orderItems(orderItems)
        .totalAmount(total)
        .status("PLACED")
        .orderDate(LocalDateTime.now())
        .build();

    Order savedOrder = orderRepository.save(order);

    // Extend cart expiration to 7 days (168 hours)
    cartClient.setCartExpiration(userId.toString(), 168);

    return savedOrder;
  }

  public List<Order> getAllOrders() {
    return orderRepository.findAll();
  }

  public Order getOrderById(Integer id) {
    return orderRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
  }

  public Order updateOrderStatus(Integer id, String status) {
    Order order = orderRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    order.setStatus(status);

    // If status is "PAID", set cart expiration to forever (0)
    if ("PAID".equalsIgnoreCase(status)) {
      cartClient.setCartExpiration(order.getUserId().toString(), 0);
    }

    return orderRepository.save(order);
  }
}
