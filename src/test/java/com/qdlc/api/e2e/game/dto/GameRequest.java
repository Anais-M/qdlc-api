package com.qdlc.api.e2e.game.dto;

public record GameRequest(
    String name,
    Long gameSystemId,
    String description,
    Integer minPlayers,
    Integer nbPlayers,
    Long organizationId) {}
