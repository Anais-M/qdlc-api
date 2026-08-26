package com.qdlc.api.booking.application.port.out;

import com.qdlc.api.tabletop.domain.entity.Game;

public interface GameLookupPort {
  Game getById(Long gameId);
}
