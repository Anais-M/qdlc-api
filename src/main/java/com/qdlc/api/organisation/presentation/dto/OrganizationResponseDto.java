package com.qdlc.api.organisation.presentation.dto;

import lombok.Builder;

/**
 * DTO representing an organization in responses.
 *
 * @param id unique identifier
 * @param name organization name
 * @param description description
 * @param city city
 * @param contact contact information
 */
@Builder
public record OrganizationResponseDto(
    Long id, String name, String description, String city, String contact) {}
