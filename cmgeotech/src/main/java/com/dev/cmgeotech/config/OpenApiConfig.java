package com.dev.cmgeotech.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI cmgeotechOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("CM Geotech API")
                        .description("Granulometric tests & admin endpoints")
                        .version("v1")
                        .contact(new Contact()
                                .name("CM Geotech")
                                .email("support@example.com"))
                        .license(new License().name("Proprietary")));
    }
}
