package com.liyaqa.liyaqa_internal_app.core.network

/**
 * Network configuration constants
 */
object NetworkConfig {
    // TODO: Update these values to match your backend configuration
    const val BASE_URL = "http://localhost:8080/api/v1"
    const val CONNECT_TIMEOUT = 30_000L // 30 seconds
    const val READ_TIMEOUT = 30_000L
    const val WRITE_TIMEOUT = 30_000L

    // API Endpoints
    object Endpoints {
        // Auth endpoints (matching backend structure at /api/v1/internal/auth/*)
        const val AUTH_LOGIN = "/internal/auth/login"
        const val AUTH_LOGOUT = "/internal/auth/logout"
        const val AUTH_REFRESH = "/internal/auth/refresh"
        const val AUTH_ME = "/internal/auth/validate"
        const val AUTH_PASSWORD_RESET_REQUEST = "/internal/auth/password-reset/request"
        const val AUTH_PASSWORD_RESET_COMPLETE = "/internal/auth/password-reset/complete"

        // Employee endpoints (matching backend structure at /api/v1/internal/employees/*)
        const val EMPLOYEES = "/internal/employees"
        fun employeeById(id: String) = "$EMPLOYEES/$id"
        fun employeeGroups(id: String) = "$EMPLOYEES/$id/groups"
        fun employeeResetPassword(id: String) = "$EMPLOYEES/$id/reset-password"
        const val EMPLOYEES_ME = "$EMPLOYEES/me"
        const val EMPLOYEES_ME_CHANGE_PASSWORD = "$EMPLOYEES/me/change-password"

        // Tenant endpoints (matching backend structure at /api/v1/internal/tenants/*)
        const val TENANTS = "/internal/tenants"
        fun tenantById(id: String) = "$TENANTS/$id"
        fun tenantByTenantId(tenantId: String) = "$TENANTS/by-tenant-id/$tenantId"
        fun tenantSuspend(id: String) = "$TENANTS/$id/suspend"
        fun tenantReactivate(id: String) = "$TENANTS/$id/reactivate"
        fun tenantAcceptTerms(id: String) = "$TENANTS/$id/accept-terms"
        fun tenantChangePlan(id: String) = "$TENANTS/$id/change-plan"
        const val TENANTS_ATTENTION_NEEDED = "$TENANTS/attention-needed"
        const val TENANTS_ANALYTICS = "$TENANTS/analytics"

        // Facility endpoints (matching backend structure at /api/v1/internal/facilities/*)
        const val FACILITIES = "/internal/facilities"
        fun facilityById(id: String) = "$FACILITIES/$id"
        fun facilitiesByTenant(tenantId: String) = "$FACILITIES/by-tenant/$tenantId"
        const val FACILITY_BRANCHES = "$FACILITIES/branches"
        fun facilityBranchById(id: String) = "$FACILITY_BRANCHES/$id"
        fun facilityBranchesByFacility(facilityId: String) = "$FACILITIES/$facilityId/branches"

        // Audit endpoints (matching backend structure)
        const val AUDIT_LOGS = "/internal/audit"
    }

    // Header keys
    object Headers {
        const val AUTHORIZATION = "Authorization"
        const val CONTENT_TYPE = "Content-Type"
        const val ACCEPT = "Accept"
        const val TENANT_ID = "X-Tenant-Id" // For multi-tenancy support
    }
}
