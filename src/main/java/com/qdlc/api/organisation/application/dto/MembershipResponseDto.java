package com.qdlc.api.organisation.application.dto;

import com.qdlc.api.organisation.domain.enums.MembershipStatus;
import com.qdlc.api.organisation.domain.enums.OrganizationRole;
import java.time.LocalDateTime;
import java.util.Set;
import lombok.Builder;

/**
 * DTO representing a membership in responses.
 *
 * @param id unique identifier
 * @param organizationId organization the user belongs to
 * @param userId the member
 * @param userFullName the member's display name
 * @param status current membership status
 * @param roles roles held within the organization
 * @param statusReason why the status last changed (e.g. revocation reason)
 * @param statusChangedAt when the status last changed
 * @param createdAt when the membership was requested
 */
@Builder
public record MembershipResponseDto(
    Long id,
    Long organizationId,
    Integer userId,
    String userFullName,
    MembershipStatus status,
    Set<OrganizationRole> roles,
    String statusReason,
    LocalDateTime statusChangedAt,
    LocalDateTime createdAt) {}
