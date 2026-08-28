package com.qdlc.api.booking.presentation;

import com.qdlc.api.booking.application.port.in.ApproveRegistrationUseCase;
import com.qdlc.api.booking.application.port.in.RejectRegistrationUseCase;
import com.qdlc.api.identity.domain.User;
import com.qdlc.api.shared.security.CurrentUser;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Game-master approval / rejection of pending registrations. */
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/registrations")
public class RegistrationApprovalController {

  private final ApproveRegistrationUseCase approveRegistration;
  private final RejectRegistrationUseCase rejectRegistration;

  /** The game master approves a pending registration on one of their sessions. */
  @PostMapping("/{id}/approve")
  public void approve(@CurrentUser User currentUser, final @PathVariable Long id) {
    log.info("POST /api/registrations/{}/approve by user {}", id, currentUser.getId());
    approveRegistration.approve(id, currentUser);
  }

  /** The game master rejects a pending registration on one of their sessions. */
  @PostMapping("/{id}/reject")
  public void reject(@CurrentUser User currentUser, final @PathVariable Long id) {
    log.info("POST /api/registrations/{}/reject by user {}", id, currentUser.getId());
    rejectRegistration.reject(id, currentUser);
  }
}
