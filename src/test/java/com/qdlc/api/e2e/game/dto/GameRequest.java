package com.qdlc.api.e2e.game.dto;

import com.qdlc.api.tabletop.presentation.dto.SessionDto;
import java.util.List;

public record GameRequest(
    String name,
    Long gameSystemId,
    String description,
    Integer nbPlayers,
    List<SessionDto> sessions) {}
