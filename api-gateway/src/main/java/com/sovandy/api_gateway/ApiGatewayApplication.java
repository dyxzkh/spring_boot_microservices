package com.sovandy.api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("school", r -> r.path("/api/schools/**")
                        .uri("http://localhost:8081"))
                .route("student", r -> r.path("/api/students/**")
                        .uri("http://localhost:8082"))
                .route("attendance", r -> r.path("/api/attendance/**")
                        .uri("http://localhost:8083"))
                .route("auth", r -> r.path("/auth/**")
                        .uri("http://localhost:8084"))
                .build();
    }
}
