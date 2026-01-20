package com.examly.springapp.configuration;

import org.springframework.context.annotation.Bean;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.servers.Server;

import java.util.List;

public class OpenAPIConfig {
    @Bean
    public OpenAPI customOpenConfig()
    {
        return new OpenAPI()
        .servers(List.of(
            new Server().url("https://8080-fcbefbeeeddfefebbbebeaddeeeaffeffa.premiumproject.examly.io")));
    }
}
