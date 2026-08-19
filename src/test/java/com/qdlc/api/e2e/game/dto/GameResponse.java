package com.qdlc.api.e2e.game.dto;

import com.qdlc.api.domain.dto.GameSystemDto;
import com.qdlc.api.domain.dto.SessionDto;
import java.util.List;

public record GameResponse(
    Integer id,
    String name,
    String description,
    Integer nbPlayers,
    List<SessionDto> sessions,
    GameSystemDto gameSystem) {}
