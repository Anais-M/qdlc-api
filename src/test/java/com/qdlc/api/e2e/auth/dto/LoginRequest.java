package com.qdlc.api.e2e.auth.dto;

public record LoginRequest(
        String email,
        String password
) {}