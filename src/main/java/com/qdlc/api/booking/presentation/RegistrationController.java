package com.qdlc.api.booking.presentation;

import com.qdlc.api.booking.application.port.in.RegisterToGameUseCase;
import com.qdlc.api.booking.application.port.in.UnregisterFromGameUseCase;
import com.qdlc.api.identity.domain.User;
import com.qdlc.api.shared.security.CurrentUser;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** REST controller for player registrations to a game. */
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/games/{gameId}/registrations")
public class RegistrationController {

  private final RegisterToGameUseCase registerToGame;
  private final UnregisterFromGameUseCase unregisterFromGame;

  /** Registers the current user to a game. */
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public void register(@CurrentUser User currentUser, final @PathVariable Long gameId) {
    log.info("POST /api/games/{}/registrations by user {}", gameId, currentUser.getId());
    registerToGame.register(currentUser, gameId);
  }

  /** Cancels the current user's own registration to a game. */
  @DeleteMapping
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void unregister(@CurrentUser User currentUser, final @PathVariable Long gameId) {
    log.info("DELETE /api/games/{}/registrations by user {}", gameId, currentUser.getId());
    unregisterFromGame.unregister(currentUser, gameId);
  }
}
