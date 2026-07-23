package com.qdlc.api.e2e.auth.dto;

public record SignupRequest(
        String email,
        String password,
        String fullName
) {}

