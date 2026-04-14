package com.trust.journalapplication.config;


import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("JournalApplication API'S")
                        .description("By Nihal")
                        .version("1.0")
                )
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8081/softjournal")
                                .description("Local Development Server"),
                        new Server()
                                .url("http://localhost:8082/softjournal")
                                .description("Live Server")
                ))
//                .tags(Arrays.asList(
//                        new Tag().name("Public Access"),
//                        new Tag().name("User API"),
//                        new Tag().name("Journal API"),
//                        new Tag().name("Admin API"),
//                        new Tag().name("COnfig ApI")
//                ))
                .addSecurityItem(new SecurityRequirement()
                        .addList("bearerAuth")
                )
                .components(new Components()
                        .addSecuritySchemes("bearerAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .in(SecurityScheme.In.HEADER)
                                        .name("Authorization")
                        )
                );
    }
}
