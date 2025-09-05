package com.realTimeApplication.chat.apigateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return  builder.routes()
            .route("userservice", r -> r.path("/users/**")
                .uri("lb://userservice"))
            .route("messageservice", r -> r.path("/messages/**")
                .uri("lb://messageservice"))
            .build();
    }
}
