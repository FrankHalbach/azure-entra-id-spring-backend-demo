package com.example.demo

import io.swagger.v3.oas.models.Components
import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.security.SecurityRequirement
import io.swagger.v3.oas.models.security.SecurityScheme
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

/* this is to tell swagger to work with access token. access token needs to be entered into swagger ui via authorize button */

@Configuration
class SwaggerConfig {

    @Bean
    fun openAPI(): OpenAPI {

        return OpenAPI()
            .info(
                Info()
                    .title("Azure OAuth2 API")
                    .version("1.0")
                    .description("API secured with Azure AD OAuth2")
            )
            .addSecurityItem(SecurityRequirement().addList("bearer-jwt"))
            .components(
                Components()
                    .addSecuritySchemes("bearer-jwt",
                        SecurityScheme()
                            .type(SecurityScheme.Type.HTTP)
                            .scheme("bearer")
                            .bearerFormat("JWT")
                    )
            )
    }
}
