package com.qdlc.api.organisation.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO used to create an organization.
 *
 * @param name organization name (required, unique)
 * @param description optional description
 * @param city city the organization is based in (required)
 * @param contact contact information (required)
 * @param creatorId user creating organization
 */
public record CreateOrganizationRequestDto(
    @NotBlank(message = "Organization name cannot be blank")
        @Size(max = 100, message = "Name must be at most 100 characters")
        String name,
    @Size(max = 500, message = "Description must be at most 500 characters") String description,
    @NotBlank(message = "City cannot be blank") String city,
    @NotBlank(message = "Contact cannot be blank") String contact,
    @NotNull Integer creatorId) {}
