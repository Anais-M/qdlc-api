package com.qdlc.api.e2e.session.dto;

/**
 * Request body for creating a session in E2E tests. {@code sessionStartAt} is kept as a raw
 * ISO-8601 string so the test controls the exact JSON sent, independently of any date serializer.
 */
public record SessionRequest(String sessionStartAt, String location) {}
