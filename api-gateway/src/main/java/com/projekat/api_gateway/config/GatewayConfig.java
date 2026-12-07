package com.projekat.api_gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("home",r->r.path("/INVENTORY-SERVICE/home")
                    .filters(f->f.rewritePath("/INVENTORY-SERVICE/home", "/book"))
                    .uri("lb://INVENTORY-SERVICE"))
                .route("users", r -> r.path("/USER-SERVICE/users")
                        .filters(f -> f.rewritePath("/USER-SERVICE/users", "/user"))
                        .uri("lb://USER-SERVICE"))

                .route("writers", r -> r.path("/CATALOG-SERVICE/writers")
                        .filters(f -> f.rewritePath("/CATALOG-SERVICE/writers", "/author"))
                        .uri("lb://CATALOG-SERVICE"))

                .route("shopping-cart", r -> r.path("/CART-SERVICE/shopping-cart")
                        .filters(f -> f.rewritePath("/CART-SERVICE/shopping-cart", "/cart"))
                        .uri("lb://CART-SERVICE"))

                .route("publishers", r -> r.path("/INVENTORY-SERVICE/publishers")
                        .filters(f -> f.rewritePath("/INVENTORY-SERVICE/publishers", "/publisher"))
                        .uri("lb://INVENTORY-SERVICE"))

                .route("suppliers", r -> r.path("/INVENTORY-SERVICE/suppliers")
                        .filters(f -> f.rewritePath("/INVENTORY-SERVICE/suppliers", "/supplier"))
                        .uri("lb://INVENTORY-SERVICE"))

                .route("orders", r -> r.path("/ORDER-SERVICE/orders")
                        .filters(f -> f.rewritePath("/ORDER-SERVICE/orders", "/order"))
                        .uri("lb://ORDER-SERVICE"))
                .build();
    }

}
