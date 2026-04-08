package com.module2.basic.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI module2BasicOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Module2 Lab Basic API")
                        .version("1.0.0")
                        .description("Basic CRUD REST API with validation and global exception handling"));
    }
}
