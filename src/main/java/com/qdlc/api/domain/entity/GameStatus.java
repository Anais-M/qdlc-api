package com.qdlc.api.domain.entity;

/** Lifecycle state of a {@link Game}. */
public enum GameStatus {
  /** Open for player registration. */
  OPEN,
  /** Cancelled after players had registered; the row is kept for history. */
  CANCELLED,
  /** Still being set up by game master. */
  DRAFT,
}
