package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI(@Value("${app.server-url:}") String serverUrl) {
        OpenAPI api = new OpenAPI().info(new Info()
                .title("Credit Card Origination API")
                .description("Apply for a credit card and activate the issued virtual card")
                .version("1.0"));
        if (!serverUrl.isBlank()) {
            api.addServersItem(new Server().url(serverUrl));
        }
        return api;
    }
}