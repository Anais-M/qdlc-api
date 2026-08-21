package com.qdlc.api.organisation.application.event;

public record MembershipApprovedEvent(
    Integer recipientId, String organizationName) {}
