package com.masterchef.MasterChef.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Master Chef Celebrity API")
                        .version("1.0")
                        .description("""
                            Documentación de la API para el proyecto Master Chef Celebrity 
                            
                            Esta API permite gestionar recetas de cocina del programa Master Chef Celebrity.
                            Los usuarios pueden registrar recetas como televidentes, participantes o chefs.
                            """));
    }
}