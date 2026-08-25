package com.qdlc.api.tabletop.application.port.in;

import com.qdlc.api.identity.domain.User;

public interface DeleteGameUseCase {
  void deleteGame(Long id, User currentUser);
}
