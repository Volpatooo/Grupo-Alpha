package com.exemplo.sistema_filmes.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI configurarSwagger() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de Filmes - API REST")
                        .version("1.0")
                        .description(
                            "Web Service REST desenvolvido para a disciplina "
                            + "de Desenvolvimento Web II. "
                            + "Permite o gerenciamento de filmes, atores "
                            + "e usuários, utilizando Spring Boot e MySQL."
                        ))
                .components(new Components()
                        .addSecuritySchemes("basicAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("basic")));
    }
}