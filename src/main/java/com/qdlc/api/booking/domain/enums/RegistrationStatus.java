package com.qdlc.api.booking.domain.enums;

import java.util.List;

public enum RegistrationStatus {
  PENDING, // created, pending approval or rejection
  APPROVED, // GM or Admin approved
  REJECTED, // GM or Admin rejected
  CANCELLED; // user cancels

  /** Statuses in which a registration is still live (session's seats count). */
  public static final List<RegistrationStatus> ACTIVE = List.of(PENDING, APPROVED);

  public boolean isActive() {
    return ACTIVE.contains(this);
  }
}
