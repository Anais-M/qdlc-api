package com.qdlc.api.organisation.application.event;

public record OrganizationApprovedEvent(
    Long organizationId, Integer recipientId, String organizationName) {}
