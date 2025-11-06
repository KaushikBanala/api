package com.example.demo.config;

import org.springframework.context.annotation.Configuration;

/**
 * CORS is configured in application.properties for Spring Cloud Gateway WebMVC.
 * This class is kept for reference but the reactive CorsWebFilter is not compatible
 * with WebMVC gateway mode. CORS configuration is handled via:
 * spring.cloud.gateway.globalcors.corsConfigurations in application.properties
 */
@Configuration
public class CorsConfig {
    // CORS is configured in application.properties
    // No need for reactive CorsWebFilter with WebMVC gateway
}
