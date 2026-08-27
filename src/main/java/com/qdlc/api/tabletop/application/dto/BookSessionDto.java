package com.qdlc.api.tabletop.application.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Builder;

@Builder
public record BookSessionDto(
    @NotNull(message = "Slot id cannot be null") Long slotId,
    @NotNull(message = "Date cannot be null") LocalDate date) {}
