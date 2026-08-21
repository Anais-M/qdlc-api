package com.qdlc.api.booking.application;

import com.qdlc.api.tabletop.domain.entity.Game;

public interface GameLookup {
  Game getById(Long gameId);
}
