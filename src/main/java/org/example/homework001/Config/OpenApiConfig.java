package org.example.homework001.Config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI ticketOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Ticket Booking API")
                        .description("Spring Homework 001 - Basic REST API for managing tickets")
                        .version("v1"))
                // "/" = same host and port the Swagger page was opened from
                // (works in IntelliJ on :9090, in Docker on :8080, and on a VPS)
                .addServersItem(new Server().url("/").description("Current server"));
    }
}
