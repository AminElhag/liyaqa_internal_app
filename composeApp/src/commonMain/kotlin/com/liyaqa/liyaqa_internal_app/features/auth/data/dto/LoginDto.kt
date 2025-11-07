package com.liyaqa.liyaqa_internal_app.features.auth.data.dto

import com.liyaqa.liyaqa_internal_app.features.auth.domain.model.User
import kotlinx.serialization.Serializable

/**
 * Login request DTO matching backend's structure
 */
@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

/**
 * Login response DTO matching backend's structure
 */
@Serializable
data class LoginResponse(
    val accessToken: String,
    val refreshToken: String? = null,
    val tokenType: String = "Bearer",
    val expiresIn: Long,
    val requiresPasswordChange: Boolean = false,
    val requires2FA: Boolean = false,
    val employee: EmployeeBasicDto?
)

/**
 * Basic employee DTO for authentication response
 */
@Serializable
data class EmployeeBasicDto(
    val id: String,
    val fullName: String,
    val email: String,
    val department: String,
    val jobTitle: String,
    val status: String
)

/**
 * User DTO matching backend's structure (deprecated - use EmployeeBasicDto)
 */
@Serializable
@Deprecated("Use EmployeeBasicDto instead")
data class UserDto(
    val id: String,
    val email: String,
    val firstName: String,
    val lastName: String,
    val role: String,
    val permissions: List<String> = emptyList(),
    val tenantId: String? = null
)

/**
 * Extension to map EmployeeBasicDto to domain User model
 */
fun EmployeeBasicDto.toDomain(): User {
    // Parse fullName into firstName and lastName
    val nameParts = fullName.split(" ", limit = 2)
    val firstName = nameParts.getOrNull(0) ?: ""
    val lastName = nameParts.getOrNull(1) ?: ""

    return User(
        id = id,
        email = email,
        firstName = firstName,
        lastName = lastName,
        role = jobTitle, // Using jobTitle as role
        permissions = emptyList(), // Permissions will be loaded from full employee data
        tenantId = null
    )
}

/**
 * Extension to map DTO to domain model (deprecated)
 */
@Deprecated("Use EmployeeBasicDto instead")
fun UserDto.toDomain(): User {
    return User(
        id = id,
        email = email,
        firstName = firstName,
        lastName = lastName,
        role = role,
        permissions = permissions,
        tenantId = tenantId
    )
}

/**
 * Extension to map LoginResponse to domain model
 */
fun LoginResponse.toDomain() = employee?.toDomain() ?: User(
    id = "",
    email = "",
    firstName = "",
    lastName = "",
    role = "",
    permissions = emptyList(),
    tenantId = null
)
