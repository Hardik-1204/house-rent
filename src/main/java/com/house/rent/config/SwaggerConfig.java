package com.house.rent.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI rentalHouseOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Rental House API")
                        .description("Spring Boot + MongoDB Rental House REST API")
                        .version("v1.0")
                        .contact(new Contact()
                                .name("Support Team")
                                .email("support@rentalhouse.com")
                                .url("https://rentalhouse.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org"))) // <-- ONLY ONE closing parenthesis here
                .externalDocs(new ExternalDocumentation()
                        .description("Project GitHub")
                        .url("https://github.com/your-repo"));
    }


}
