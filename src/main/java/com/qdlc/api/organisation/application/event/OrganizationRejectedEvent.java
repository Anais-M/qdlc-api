package com.qdlc.api.organisation.application.event;

public record OrganizationRejectedEvent(
    Long organizationId, Integer recipientId, String organizationName) {}
