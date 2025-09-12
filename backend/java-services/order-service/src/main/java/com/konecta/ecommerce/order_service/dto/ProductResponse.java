package com.konecta.ecommerce.order_service.dto;

import java.math.BigDecimal;

public record ProductResponse(Integer id, String name, String description, BigDecimal price, Integer stock) {

}
