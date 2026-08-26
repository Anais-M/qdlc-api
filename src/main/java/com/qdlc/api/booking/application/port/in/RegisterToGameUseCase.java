package com.qdlc.api.booking.application.port.in;

import com.qdlc.api.identity.domain.User;

public interface RegisterToGameUseCase {
  void register(User player, Long gameId);
}
