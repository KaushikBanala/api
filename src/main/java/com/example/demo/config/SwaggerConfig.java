package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springdoc.core.GroupedOpenApi;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Telecom Dunning and Curing Services API")
                        .version("1.0.0")
                        .description("API Gateway for Telecom Dunning and Curing Services")
                        .contact(new Contact()
                                .name("API Support")
                                .email("support@example.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .servers(List.of(
                        new Server().url("http://localhost:1234").description("Local Development Server"),
                        new Server().url("https://api.example.com").description("Production Server")
                ));
    }

    @Bean
    public GroupedOpenApi allServicesApi() {
        return GroupedOpenApi.builder()
                .group("all-services")
                .pathsToMatch("/**")
                .addOpenApiCustomizer(openApiCustomizer())
                .addOperationCustomizer(operationCustomizer())
                .build();
    }

    @Bean
    public GroupedOpenApi authServiceApi() {
        return GroupedOpenApi.builder()
                .group("auth-service")
                .pathsToMatch("/auth/**")
                .build();
    }

    @Bean
    public GroupedOpenApi customerServiceApi() {
        return GroupedOpenApi.builder()
                .group("customer-service")
                .pathsToMatch("/customers/**")
                .build();
    }

    @Bean
    public GroupedOpenApi dunningServiceApi() {
        return GroupedOpenApi.builder()
                .group("dunning-service")
                .pathsToMatch("/rules/**", "/events/**", "/curing/**")
                .build();
    }

    @Bean
    public GroupedOpenApi notificationServiceApi() {
        return GroupedOpenApi.builder()
                .group("notification-service")
                .pathsToMatch("/notifications/**")
                .build();
    }

    @Bean
    public OpenApiCustomizer openApiCustomizer() {
        return openApi -> {
            // Add custom extensions
            openApi.addExtension("x-api-gateway", "spring-cloud-gateway");
            openApi.addExtension("x-telecom-service", "dunning-and-curing");
            openApi.getInfo().addExtension("x-version-info", "1.0.0");
        };
    }

    @Bean
    public OperationCustomizer operationCustomizer() {
        return (operation, handlerMethod) -> {
            // Add custom extensions to operations
            operation.addExtension("x-gateway-routed", true);
            return operation;
        };
    }
}
