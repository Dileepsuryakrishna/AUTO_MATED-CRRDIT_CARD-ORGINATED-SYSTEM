package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
   return new OpenAPI()
        .addServersItem(new io.swagger.v3.oas.models.servers.Server().url(".."))
        .info(new Info()
                .title("Credit Card Origination API")
                .description("Apply for a credit card and activate the issued virtual card")
                .version("1.0"));
    }
}