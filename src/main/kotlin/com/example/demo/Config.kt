package com.example.demo

import io.swagger.v3.oas.models.Components
import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.security.*
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration


//@Profile("dev")
@Configuration
class OpenApiConfig {

    @Value("\${spring.frontend.azure-ad.tenant-id}")
    private lateinit var tenantId: String


    @Value("\${AZURE_BACKEND_CLIENT_ID}")
    private lateinit var backendClientId: String

    @Bean
    fun customOpenAPI(): OpenAPI {
        return OpenAPI()
            .info(
                Info()
                    .title("Azure OAuth2 API")
                    .version("1.0")
                    .description("API secured with Azure AD OAuth2")
            )
            .components(
                Components()
                    .addSecuritySchemes("azure-oauth2",
                        SecurityScheme()
                            .type(SecurityScheme.Type.OAUTH2)
                            .flows(
                                OAuthFlows()
                                    .authorizationCode(
                                        OAuthFlow()
                                            .authorizationUrl("https://login.microsoftonline.com/$tenantId/oauth2/v2.0/authorize")
                                            .tokenUrl("https://login.microsoftonline.com/$tenantId/oauth2/v2.0/token")
                                            .scopes(
                                                Scopes()
                                                .addString(
                                                    "api://$backendClientId/access_as_user",
                                                    "Access API as user")
                                                .addString(
                                                    "User.Read",
                                                    "Read user profile")

                                        )
                                    )
                            )
                    )
                    .addSecuritySchemes("bearer-jwt",
                        SecurityScheme()
                            .type(SecurityScheme.Type.HTTP)
                            .scheme("bearer")
                            .bearerFormat("JWT")
                    )
            )
            .addSecurityItem(SecurityRequirement().addList("azure-oauth2"))
            .addSecurityItem(SecurityRequirement().addList("bearer-jwt"))

    }
}

