package com.qdlc.api.organisation.application.event;

public record MembershipRejectedEvent(
        Integer recipientId, String organizationName) {}
