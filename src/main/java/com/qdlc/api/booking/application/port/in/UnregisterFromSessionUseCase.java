package com.qdlc.api.booking.application.port.in;

import com.qdlc.api.identity.domain.User;

public interface UnregisterFromSessionUseCase {
  void unregister(User player, Long sessionId);
}
