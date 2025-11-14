package com.dentaflow.auth.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI authServiceAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("DentaFlow Auth Service API")
                        .description("Authentication and Authorization Service for DentaFlow Dental Management System")
                        .version("1.0")
                        .contact(new Contact()
                                .name("DentaFlow Team")
                                .email("contact@dentaflow.com")));
    }
}
