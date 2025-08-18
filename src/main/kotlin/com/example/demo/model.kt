package com.example.demo

data class UserProfile(
    val id: String,
    val name: String,
    val uniqueName: String,
    val upn: String,
    val givenName: String,
    val familyName: String,
    val email: String,
    val roles: List<String> = emptyList(),
    val clientId:String,
    val tenantId:String
)

data class ApiResponse<T>(
    val success: Boolean,
    val data: T? = null,
    val message: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)

data class PublicInfo(
    val message: String,
    val version: String,
    val timestamp: Long = System.currentTimeMillis()
)