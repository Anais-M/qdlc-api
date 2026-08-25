package com.qdlc.api.tabletop.application.port.in;

import com.qdlc.api.tabletop.application.dto.GameResponseDto;

public interface GetGameQuery {
  GameResponseDto getGame(Long id);
}
