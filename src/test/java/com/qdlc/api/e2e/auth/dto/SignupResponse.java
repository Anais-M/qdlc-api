package com.qdlc.api.e2e.auth.dto;

public record SignupResponse(String token, long expiresIn) {
}
