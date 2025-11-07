package com.liyaqa.liyaqa_internal_app.features.tenant.domain.model

/**
 * Tenant domain model representing customer organizations (sports facilities).
 * Manages subscription and settings for multi-tenant architecture.
 * Updated to match backend's TenantResponse structure
 */
data class Tenant(
    val id: String,
    val tenantId: String,
    val name: String,
    val status: TenantStatus,
    val subscriptionStatus: SubscriptionStatus,
    val planTier: SubscriptionTier,

    // Contact
    val contactEmail: String,
    val contactPhone: String? = null,
    val contactPerson: String? = null,

    // Billing
    val billingEmail: String,
    val billingAddress: String? = null,
    val taxId: String? = null,

    // Multi-tenancy
    val subdomain: String? = null,
    val tenantUrl: String? = null,

    // Contract
    val contractStartDate: String? = null,
    val contractEndDate: String? = null,
    val termsAcceptedAt: String? = null,
    val termsVersion: String? = null,

    // Metadata
    val description: String? = null,
    val facilityType: String? = null,
    val timezone: String,
    val locale: String,

    // Status tracking
    val suspendedAt: String? = null,
    val suspensionReason: String? = null,

    // Audit
    val createdAt: String,
    val updatedAt: String? = null,
    val createdByName: String? = null
) {
    val isActive: Boolean
        get() = status == TenantStatus.ACTIVE

    val hasActiveSubscription: Boolean
        get() = subscriptionStatus == SubscriptionStatus.ACTIVE

    // Backwards compatibility - use tenantId as slug
    val slug: String
        get() = tenantId

    // Backwards compatibility - using planTier
    val subscriptionTier: SubscriptionTier
        get() = planTier
}

/**
 * Tenant status enum matching backend
 */
enum class TenantStatus {
    PENDING_ACTIVATION,
    ACTIVE,
    SUSPENDED,
    TERMINATED
}

/**
 * Subscription tier enum matching backend (called PlanTier on backend)
 */
enum class SubscriptionTier {
    FREE,
    STARTER,
    PROFESSIONAL,
    ENTERPRISE,
    CUSTOM
}

/**
 * Subscription status enum matching backend
 */
enum class SubscriptionStatus {
    TRIAL,
    ACTIVE,
    PAST_DUE,
    CANCELLED,
    EXPIRED,
    LIFETIME
}
