package com.liyaqa.liyaqa_internal_app.features.employee.data.dto

import com.liyaqa.liyaqa_internal_app.features.employee.domain.model.Employee
import com.liyaqa.liyaqa_internal_app.features.employee.domain.model.EmployeeGroup
import com.liyaqa.liyaqa_internal_app.features.employee.domain.model.EmployeeStatus
import com.liyaqa.liyaqa_internal_app.features.employee.domain.model.Permission
import kotlinx.serialization.Serializable

/**
 * Employee DTO for API responses matching backend's EmployeeResponse
 */
@Serializable
data class EmployeeDto(
    val id: String,
    val firstName: String,
    val lastName: String,
    val fullName: String,
    val email: String,
    val employeeNumber: String? = null,
    val status: String,
    val department: String,
    val jobTitle: String,
    val phoneNumber: String? = null,
    val groups: List<EmployeeGroupDto> = emptyList(),
    val permissions: List<String> = emptyList(),
    val lastLoginAt: String? = null,
    val failedLoginAttempts: Int = 0,
    val mustChangePassword: Boolean = false,
    val createdAt: String,
    val updatedAt: String
)

/**
 * Employee group DTO
 */
@Serializable
data class EmployeeGroupDto(
    val id: String,
    val name: String,
    val description: String? = null,
    val permissions: List<String> = emptyList()
)

/**
 * Create employee request DTO matching backend structure
 */
@Serializable
data class CreateEmployeeRequest(
    val firstName: String,
    val lastName: String,
    val email: String,
    val department: String,
    val jobTitle: String,
    val phoneNumber: String? = null,
    val groupIds: List<String>? = null
)

/**
 * Update employee request DTO matching backend structure
 */
@Serializable
data class UpdateEmployeeRequest(
    val firstName: String? = null,
    val lastName: String? = null,
    val department: String? = null,
    val jobTitle: String? = null,
    val phoneNumber: String? = null,
    val status: String? = null
)

/**
 * Update groups request DTO (backend uses PUT /employees/{id}/groups)
 */
@Serializable
data class UpdateGroupsRequest(
    val groupIds: List<String>
)

/**
 * Employee list response with pagination
 */
@Serializable
data class EmployeePageResponse(
    val content: List<EmployeeDto>,
    val totalElements: Long,
    val totalPages: Int,
    val size: Int,
    val number: Int,
    val first: Boolean,
    val last: Boolean
)

// Extension functions for DTO to Domain mapping

fun EmployeeDto.toDomain(): Employee {
    return Employee(
        id = id,
        email = email,
        firstName = firstName,
        lastName = lastName,
        employeeNumber = employeeNumber ?: "",
        phoneNumber = phoneNumber,
        status = EmployeeStatus.valueOf(status),
        isSystemAccount = false, // Not provided by backend, default to false
        locale = "en_US", // Not provided by backend, default to en_US
        timezone = "UTC", // Not provided by backend, default to UTC
        department = department,
        jobTitle = jobTitle,
        hireDate = null, // Not provided by backend
        groups = groups.map { it.toDomain() },
        permissions = permissions.mapNotNull {
            try { Permission.valueOf(it) } catch (e: Exception) { null }
        },
        lastLoginAt = lastLoginAt,
        failedLoginAttempts = failedLoginAttempts,
        lockedUntil = null, // Backend doesn't have lockedUntil in response
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun EmployeeGroupDto.toDomain(): EmployeeGroup {
    return EmployeeGroup(
        id = id,
        name = name,
        description = description,
        permissions = permissions.mapNotNull {
            try { Permission.valueOf(it) } catch (e: Exception) { null }
        }
    )
}
