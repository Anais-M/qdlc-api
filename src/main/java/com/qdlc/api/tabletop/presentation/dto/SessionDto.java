package com.qdlc.api.tabletop.presentation.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import lombok.Builder;

@Builder
public record SessionDto(
    @NotNull(message = "Session date cannot be null") LocalDateTime sessionStartAt,
    String location) {}
