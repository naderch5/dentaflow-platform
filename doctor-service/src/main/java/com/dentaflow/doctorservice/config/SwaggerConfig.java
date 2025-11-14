package com.dentaflow.doctorservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI doctorServiceAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("DentaFlow Doctor Service API")
                        .description("Doctor Management Service for DentaFlow Dental Management System")
                        .version("1.0")
                        .contact(new Contact()
                                .name("DentaFlow Team")
                                .email("contact@dentaflow.com")));
    }
}
