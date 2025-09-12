package com.konecta.ecommerce.order_service.dto;

import java.util.List;

public record OrderRequest(
    Integer userId,
    List<OrderItemRequest> orderItems
) {
    public record OrderItemRequest(
        Integer productId,
        Integer quantity
    ) {}
}
