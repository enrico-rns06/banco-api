package br.edu.escola.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bancoApiOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Banco API")
                .description("API REST de contas e clientes com arquitetura em camadas, DTOs, validação e migrations Flyway.")
                .version("1.0.0"));
    }
}