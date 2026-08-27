package com.qdlc.api.tabletop.domain;

import com.qdlc.api.tabletop.domain.entity.Session;

/**
 * Validation state of a {@link Session}. Free-location sessions are {@code CONFIRMED} by default.
 */
public enum SessionStatus {
  /** Booked on a slot, awaiting association-admin validation. */
  PENDING,
  /** Validated by an association admin, or a free-location session confirmed by default. */
  CONFIRMED,
}
