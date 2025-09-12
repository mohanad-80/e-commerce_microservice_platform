package com.konecta.ecommerce.api_gateway.routes;

import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RequestPredicates;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
public class Routes {

  @Bean
  public RouterFunction<ServerResponse> productServiceRoute() {
    return GatewayRouterFunctions.route("product_service")
        .route(RequestPredicates.path("/api/product/**"), HandlerFunctions.http("http://localhost:8080"))
        .build();
  }

  @Bean
  public RouterFunction<ServerResponse> orderServiceRoute() {
    return GatewayRouterFunctions.route("order_service")
        .route(RequestPredicates.path("/api/order/**"), HandlerFunctions.http("http://localhost:8081"))
        .build();
  }

  @Bean
  public RouterFunction<ServerResponse> cartServiceRoute() {
    return GatewayRouterFunctions.route("cart_service")
        .route(RequestPredicates.path("/api/cart/**"), HandlerFunctions.http("http://localhost:8082"))
        .build();
  }

  @Bean
  public RouterFunction<ServerResponse> paymentServiceRoute() {
    return GatewayRouterFunctions.route("payment_service")
        .route(RequestPredicates.path("/api/payment/**"), HandlerFunctions.http("http://localhost:8083"))
        .build();
  }
}
