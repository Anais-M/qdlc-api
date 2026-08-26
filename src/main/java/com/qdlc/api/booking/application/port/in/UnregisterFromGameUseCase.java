package com.qdlc.api.booking.application.port.in;

import com.qdlc.api.identity.domain.User;

public interface UnregisterFromGameUseCase {
  void unregister(User player, Long gameId);
}
