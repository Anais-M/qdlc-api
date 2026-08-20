package com.qdlc.api.organisation.presentation.dto;

import jakarta.validation.constraints.Size;

/**
 * DTO used to revoke a membership.
 *
 * @param reason optional justification, stored on the membership
 */
public record RevokeMembershipRequestDto(
    @Size(max = 500, message = "Reason must be at most 500 characters") String reason) {}
