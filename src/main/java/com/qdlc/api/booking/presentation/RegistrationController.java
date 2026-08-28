package com.qdlc.api.booking.presentation;

import com.qdlc.api.booking.application.port.in.RegisterToSessionUseCase;
import com.qdlc.api.booking.application.port.in.UnregisterFromSessionUseCase;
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

/** REST controller for player registrations to a session. */
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/sessions/{sessionId}/registrations")
public class RegistrationController {

  private final RegisterToSessionUseCase registerToSession;
  private final UnregisterFromSessionUseCase unregisterFromSession;

  /** Registers the current user to a session. */
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public void register(@CurrentUser User currentUser, final @PathVariable Long sessionId) {
    log.info("POST /api/sessions/{}/registrations by user {}", sessionId, currentUser.getId());
    registerToSession.register(currentUser, sessionId);
  }

  /** Cancels the current user's own registration to a session. */
  @DeleteMapping
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void unregister(@CurrentUser User currentUser, final @PathVariable Long sessionId) {
    log.info("DELETE /api/sessions/{}/registrations by user {}", sessionId, currentUser.getId());
    unregisterFromSession.unregister(currentUser, sessionId);
  }
}
