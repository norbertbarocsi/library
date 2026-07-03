package com.baeldung.library.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

/**
 * Configures OpenAPI documentation
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Configuration
public class OpenApiConfig {

    private static final String BASIC_AUTH = "basicAuth";

    @Bean
    public OpenAPI libraryOpenAPI() {
        return new OpenAPI().info(
                new Info()
                        .title("Library API")
                        .version("0.1.0-SNAPSHOT")
                        .description("REST API for library author operations"))
                .addSecurityItem(new SecurityRequirement().addList(BASIC_AUTH))
                .components(
                        new Components()
                                .addSecuritySchemes(BASIC_AUTH, new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("basic")));
    }
}
