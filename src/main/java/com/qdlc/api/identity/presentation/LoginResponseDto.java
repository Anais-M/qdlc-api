package com.qdlc.api.identity.presentation;

public record LoginResponseDto(String token, long expiresIn) {}
