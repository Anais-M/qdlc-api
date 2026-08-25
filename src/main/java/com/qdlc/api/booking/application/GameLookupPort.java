package com.qdlc.api.booking.application;

import com.qdlc.api.tabletop.domain.entity.Game;

public interface GameLookupPort {
  Game getById(Long gameId);
}
