package com.liyaqa.liyaqa_internal_app.features.employee.domain.model

/**
 * Employee domain model for internal team members.
 * Represents Liyaqa team employees with RBAC permissions.
 */
data class Employee(
    val id: String,
    val email: String,
    val firstName: String,
    val lastName: String,
    val employeeNumber: String,
    val phoneNumber: String?,
    val status: EmployeeStatus,
    val isSystemAccount: Boolean,
    val locale: String,
    val timezone: String,
    val department: String?,
    val jobTitle: String?,
    val hireDate: String?,
    val groups: List<EmployeeGroup> = emptyList(),
    val permissions: List<Permission> = emptyList(),
    val lastLoginAt: String?,
    val failedLoginAttempts: Int,
    val lockedUntil: String?,
    val createdAt: String,
    val updatedAt: String
) {
    val fullName: String
        get() = "$firstName $lastName"

    val isActive: Boolean
        get() = status == EmployeeStatus.ACTIVE

    val isLocked: Boolean
        get() = lockedUntil != null

    /**
     * Check if employee has a specific permission
     */
    fun hasPermission(permission: Permission): Boolean {
        return permissions.contains(permission)
    }

    /**
     * Check if employee has any of the specified permissions
     */
    fun hasAnyPermission(vararg requiredPermissions: Permission): Boolean {
        return requiredPermissions.any { permissions.contains(it) }
    }

    /**
     * Check if employee has all specified permissions
     */
    fun hasAllPermissions(vararg requiredPermissions: Permission): Boolean {
        return requiredPermissions.all { permissions.contains(it) }
    }

    /**
     * Check if employee is in a specific group
     */
    fun hasGroup(group: EmployeeGroup): Boolean {
        return groups.contains(group)
    }
}

/**
 * Employee status enum matching backend
 */
enum class EmployeeStatus {
    ACTIVE,
    SUSPENDED,
    TERMINATED
}

/**
 * Employee group model
 */
data class EmployeeGroup(
    val id: String,
    val name: String,
    val description: String?,
    val permissions: List<Permission> = emptyList()
)

/**
 * Permission enum matching backend (89 permissions)
 * Updated to match liyaqa-backend Permission enum exactly
 */
enum class Permission {
    // Employee Management
    EMPLOYEE_VIEW,
    EMPLOYEE_CREATE,
    EMPLOYEE_UPDATE,
    EMPLOYEE_DELETE,
    EMPLOYEE_SUSPEND,

    // Group Management
    GROUP_VIEW,
    GROUP_CREATE,
    GROUP_UPDATE,
    GROUP_DELETE,
    GROUP_ASSIGN_PERMISSIONS,

    // Tenant Management
    TENANT_VIEW,
    TENANT_CREATE,
    TENANT_UPDATE,
    TENANT_DELETE,
    TENANT_SUSPEND,
    TENANT_ACCESS_DATA, // Can access tenant's data for support

    // Facility Management
    FACILITY_VIEW,
    FACILITY_CREATE,
    FACILITY_UPDATE,
    FACILITY_DELETE,
    FACILITY_MANAGE_BRANCHES, // Can add/edit/delete branches

    // Support Operations
    SUPPORT_VIEW_TICKETS,
    SUPPORT_HANDLE_TICKETS,
    SUPPORT_ESCALATE,
    SUPPORT_IMPERSONATE_TENANT, // Dangerous - for senior support only

    // Deal & Payment Management
    DEAL_VIEW,
    DEAL_CREATE,
    DEAL_UPDATE,
    DEAL_APPROVE,
    PAYMENT_VIEW,
    PAYMENT_PROCESS,
    PAYMENT_REFUND,

    // System Administration
    SYSTEM_VIEW_LOGS,
    SYSTEM_VIEW_METRICS,
    SYSTEM_CONFIGURE,
    SYSTEM_MAINTENANCE_MODE,

    // Audit & Compliance
    AUDIT_VIEW_LOGS,
    AUDIT_EXPORT_REPORTS,
    AUDIT_DELETE_LOGS, // Very restricted - compliance only

    // Booking Management (Facility Operations)
    BOOKING_VIEW,
    BOOKING_CREATE,
    BOOKING_UPDATE,
    BOOKING_CANCEL,
    BOOKING_CHECKIN,
    BOOKING_MANAGE_ALL, // Can manage any booking

    // Court Management
    COURT_VIEW,
    COURT_CREATE,
    COURT_UPDATE,
    COURT_DELETE,
    COURT_MANAGE,

    // Member Management (Facility)
    MEMBER_VIEW,
    MEMBER_CREATE,
    MEMBER_UPDATE,
    MEMBER_DELETE,

    // Membership Management
    MEMBERSHIP_VIEW,
    MEMBERSHIP_CREATE,
    MEMBERSHIP_CANCEL,
    MEMBERSHIP_MANAGE
}
