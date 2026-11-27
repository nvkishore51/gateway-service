package com.MovieReviewSystem.GatewayService.configurations;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class GatewayConfig {

    @Bean
    @Profile("!prod")
    public RouteLocator customRoutes(RouteLocatorBuilder builder){
        return builder.routes()
                .route("MovieService",
                        r->r.path("/movies/**")
                                .uri("http://localhost:5152"))
                .route("ReviewService",
                        r->r.path("/review/**")
                                .uri("http://localhost:5153"))
                .build();
    }

    @Bean
    @Profile("prod")
    public RouteLocator customRoutesProd(RouteLocatorBuilder builder){
        return builder.routes()
                .route("MovieService",
                        r->r.path("/movies/**")
                                .uri("http://movie-service:5152"))
                .route("ReviewService",
                        r->r.path("/review/**")
                                .uri("http://review-service:5153"))
                .build();
    }
}
