package com.qdlc.api.organisation.application.event;

public record MembershipRevokedEvent(Integer recipientId, String organizationName) {}
