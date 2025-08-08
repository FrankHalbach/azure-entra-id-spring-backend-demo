package com.example.demo

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service
import org.springframework.web.bind.annotation.*
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.ResponseEntity


@Component
@ConfigurationProperties(prefix = "spring.frontend.azure-ad")
class FrontendAzureAdProperties {
    lateinit var tenantId: String
    lateinit var clientId: String
    lateinit var redirectUri: String
    var graphScopes: List<String> = emptyList()
    var apiScopes: List<String> = emptyList()
    lateinit var authority: String
}

@Service
class FrontendConfigService(private val properties: FrontendAzureAdProperties) {

    fun getAzureAdConfig(): Map<String, Any> {
        return mapOf(
            "tenantId" to properties.tenantId,
            "clientId" to properties.clientId,
            "redirectUri" to properties.redirectUri,
            "graphScopes" to properties.graphScopes,
            "apiScopes" to properties.apiScopes,
            "authority" to properties.authority
        )
    }
}

@RestController
@RequestMapping("/api/config")
@Tag(name = "Configuration", description = "Frontend configuration endpoints")
class ConfigController(private val frontendConfigService: FrontendConfigService) {

    @GetMapping("/azure-ad")
    fun getAzureAdConfig(): ResponseEntity<Map<String, Any>> {
        return ResponseEntity.ok(frontendConfigService.getAzureAdConfig())
    }
}
