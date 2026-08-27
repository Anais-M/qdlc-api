package com.qdlc.api.tabletop.presentation;

import com.qdlc.api.shared.security.AuthUtils;
import com.qdlc.api.tabletop.application.dto.SessionResponseDto;
import com.qdlc.api.tabletop.application.port.in.RejectSessionUseCase;
import com.qdlc.api.tabletop.application.port.in.ValidateSessionUseCase;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Association-admin validation of booked sessions. */
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/sessions")
public class SessionValidationController {
  private final AuthUtils authUtils;
  private final ValidateSessionUseCase validateSession;
  private final RejectSessionUseCase rejectSession;

  @PostMapping("/{id}/validate")
  public SessionResponseDto validate(final @PathVariable Long id) {
    var admin = authUtils.getCurrentUser();
    log.info("POST /api/sessions/{}/validate by user {}", id, admin.getId());
    return validateSession.validate(id, admin);
  }

  @PostMapping("/{id}/reject")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void reject(final @PathVariable Long id) {
    var admin = authUtils.getCurrentUser();
    log.info("POST /api/sessions/{}/reject by user {}", id, admin.getId());
    rejectSession.reject(id, admin);
  }
}
