package org.example.movieapi.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI movieApiDocs() {
        return new OpenAPI()
                .info(new Info()
                        .title("Movie API Documentation")
                        .description(" REST API for managing movies ")
                        .version("1.0"));
    }
}
