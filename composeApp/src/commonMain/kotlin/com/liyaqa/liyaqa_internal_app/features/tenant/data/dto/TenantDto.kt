package com.liyaqa.liyaqa_internal_app.features.tenant.data.dto

import com.liyaqa.liyaqa_internal_app.features.tenant.domain.model.Tenant
import com.liyaqa.liyaqa_internal_app.features.tenant.domain.model.TenantStatus
import com.liyaqa.liyaqa_internal_app.features.tenant.domain.model.SubscriptionTier
import com.liyaqa.liyaqa_internal_app.features.tenant.domain.model.SubscriptionStatus
import kotlinx.serialization.Serializable

@Serializable
data class TenantDto(
    val id: String,
    val tenantId: String,
    val name: String,
    val status: String,
    val subscriptionStatus: String,
    val planTier: String,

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
)

@Serializable
data class CreateTenantRequest(
    val tenantId: String,
    val name: String,

    // Contact Information
    val contactEmail: String,
    val contactPhone: String? = null,
    val contactPerson: String? = null,

    // Billing Information
    val billingEmail: String,
    val billingAddress: String? = null,
    val taxId: String? = null,

    // Subscription
    val planTier: String = "FREE",

    // Multi-tenancy
    val subdomain: String? = null,

    // Contract
    val contractStartDate: String? = null,
    val contractEndDate: String? = null,

    // Additional Info
    val description: String? = null,
    val facilityType: String? = null,
    val timezone: String = "UTC",
    val locale: String = "en_US"
)

@Serializable
data class UpdateTenantRequest(
    val name: String? = null,

    // Contact Information
    val contactEmail: String? = null,
    val contactPhone: String? = null,
    val contactPerson: String? = null,

    // Billing Information
    val billingEmail: String? = null,
    val billingAddress: String? = null,
    val taxId: String? = null,

    // Subscription
    val planTier: String? = null,

    // Contract
    val contractStartDate: String? = null,
    val contractEndDate: String? = null,

    // Additional Info
    val description: String? = null,
    val facilityType: String? = null,
    val timezone: String? = null,
    val locale: String? = null
)

@Serializable
data class TenantPageResponse(
    val content: List<TenantDto>,
    val totalElements: Long,
    val totalPages: Int,
    val size: Int,
    val number: Int,
    val first: Boolean,
    val last: Boolean
)

fun TenantDto.toDomain(): Tenant {
    return Tenant(
        id = id,
        tenantId = tenantId,
        name = name,
        status = TenantStatus.valueOf(status),
        subscriptionStatus = SubscriptionStatus.valueOf(subscriptionStatus),
        planTier = SubscriptionTier.valueOf(planTier),

        // Contact
        contactEmail = contactEmail,
        contactPhone = contactPhone,
        contactPerson = contactPerson,

        // Billing
        billingEmail = billingEmail,
        billingAddress = billingAddress,
        taxId = taxId,

        // Multi-tenancy
        subdomain = subdomain,
        tenantUrl = tenantUrl,

        // Contract
        contractStartDate = contractStartDate,
        contractEndDate = contractEndDate,
        termsAcceptedAt = termsAcceptedAt,
        termsVersion = termsVersion,

        // Metadata
        description = description,
        facilityType = facilityType,
        timezone = timezone,
        locale = locale,

        // Status tracking
        suspendedAt = suspendedAt,
        suspensionReason = suspensionReason,

        // Audit
        createdAt = createdAt,
        updatedAt = updatedAt,
        createdByName = createdByName
    )
}
