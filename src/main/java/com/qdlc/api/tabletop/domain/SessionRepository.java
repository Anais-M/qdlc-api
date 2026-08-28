package com.qdlc.api.tabletop.domain;

import com.qdlc.api.organisation.domain.Slot;
import com.qdlc.api.tabletop.domain.entity.Game;
import com.qdlc.api.tabletop.domain.entity.Session;
import com.qdlc.api.tabletop.domain.exception.SessionNotFoundException;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepository extends JpaRepository<Session, Long> {

  boolean existsByGameAndStatus(Game game, SessionStatus status);

  /** Loads a session by id or throws {@link SessionNotFoundException}. */
  default Session getByIdOrThrow(Long id) {
    return findById(id).orElseThrow(() -> new SessionNotFoundException(id));
  }

  boolean existsBySlotAndSessionDateAndStatus(
      Slot slot, LocalDate sessionDate, SessionStatus status);

  List<Session> findBySlotAndSessionDateAndStatus(
      Slot slot, LocalDate sessionDate, SessionStatus status);
}
