package com.qdlc.api.controller;

import com.qdlc.api.security.AuthUtils;
import com.qdlc.api.service.RegistrationService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for player registrations to a game. Registrations are a nested resource under a
 * game ({@code /games/{gameId}/registrations}) but own their lifecycle, hence a dedicated
 * controller (same rationale as {@code SessionController}).
 */
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/games/{gameId}/registrations")
public class RegistrationController {

  private final RegistrationService registrationService;

  private final AuthUtils authUtils;

  /** Registers the current user to a game. */
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public void register(final @PathVariable Long gameId) {
    var currentUser = authUtils.getCurrentUser();
    log.info("POST /api/games/{}/registrations by user {}", gameId, currentUser.getId());
    registrationService.register(currentUser, gameId);
  }

  /** Cancels the current user's own registration to a game. */
  @DeleteMapping
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void unregister(final @PathVariable Long gameId) {
    var currentUser = authUtils.getCurrentUser();
    log.info("DELETE /api/games/{}/registrations by user {}", gameId, currentUser.getId());
    registrationService.unregister(currentUser, gameId);
  }
}
