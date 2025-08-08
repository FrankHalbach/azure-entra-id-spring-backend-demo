package com.example.demo

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api")
@Tag(name = "API", description = "Main API endpoints")
class ApiController {

    @GetMapping("/public/info")
    @Operation(summary = "Get public information", description = "Returns public information without authentication")
    fun getPublicInfo(): ResponseEntity<ApiResponse<PublicInfo>> {
        val info = PublicInfo(
            message = "This is a public endpoint",
            version = "1.0.0"
        )
        return ResponseEntity.ok(ApiResponse(success = true, data = info))
    }

    @GetMapping("/user/profile")
    @Operation(
        summary = "Get user profile", 
        description = "Returns authenticated user's profile information",
        security = [SecurityRequirement(name = "bearer-jwt"), SecurityRequirement(name = "azure-oauth2")]
    )
    fun getUserProfile(@AuthenticationPrincipal jwt: Jwt): ResponseEntity<ApiResponse<UserProfile>> {
        val profile = UserProfile(
            id = jwt.getClaimAsString("sub") ?: jwt.getClaimAsString("oid") ?: "unknown",
            name = jwt.getClaimAsString("name") ?: jwt.getClaimAsString("preferred_username") ?: "Unknown User",
            email = jwt.getClaimAsString("email") ?: jwt.getClaimAsString("preferred_username") ?: "no-email",
            roles = jwt.getClaimAsStringList("roles") ?: emptyList(),
            clientId = jwt.getClaimAsString("appid"),
            tenantId = jwt.getClaimAsString("tid")
        )
        return ResponseEntity.ok(ApiResponse(success = true, data = profile))
    }

}
