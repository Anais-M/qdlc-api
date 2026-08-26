package com.qdlc.api.booking.infrastructure;

import com.qdlc.api.booking.application.port.out.GameLookupPort;
import com.qdlc.api.tabletop.domain.GameRepository;
import com.qdlc.api.tabletop.domain.entity.Game;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class GameLookupAdapter implements GameLookupPort {

  private final GameRepository gameRepository;

  @Override
  public Game getById(Long gameId) {
    return gameRepository.getByIdOrThrow(gameId);
  }
}
