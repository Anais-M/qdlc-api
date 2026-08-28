package com.qdlc.api.tabletop.application.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.util.List;
import lombok.Builder;

@Builder
public record UpdateGameRequestDto(
    @Size(max = 100, message = "Game name must be at most 100 characters") String name,
    @Size(max = 500, message = "Description must be at most 500 characters") String description,
    @Positive(message = "Number of players must be positive") Integer nbPlayers,
    @Positive(message = "Number of players must be positive") Integer minPlayers,
    List<SessionDto> sessions) {}
