package com.qdlc.api.organisation.domain;

public enum MembershipStatus {
  PENDING, // created, pending approval or rejection
  ACTIVE, // GM or Admin approved
  REVOKED, // GM or Admin rejected
  CANCELLED, // user cancels
}
