package com.module2.advanced.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI module2AdvancedOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Module2 Lab Advanced API")
                        .version("1.0.0")
                        .description("Advanced REST API with relationships, pagination, sorting and custom queries"));
    }
}
