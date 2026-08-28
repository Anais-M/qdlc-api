package com.qdlc.api.tabletop.domain;

import com.qdlc.api.tabletop.domain.entity.Session;

/**
 * Validation state of a {@link Session}. Free-location sessions are {@code CONFIRMED} by default.
 */
public enum SessionStatus {
  /** Proposed session, waiting for players signup. */
  PROPOSED,
  /** Validated once minPlayers reached, or a free-location session confirmed by default. */
  CONFIRMED,
  /** Cancelled — e.g. a losing proposal once another session confirmed the same slot. */
  CANCELLED,
}
