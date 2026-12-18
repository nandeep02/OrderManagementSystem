package com.ordermanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI orderManagementOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Order Management System API")
                        .description("REST APIs for managing customer orders. "
                                + "Supports creating, fetching, updating, "
                                + "deleting, searching and filtering orders.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Nandeep S")));
    }
}
