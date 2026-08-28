package com.qdlc.api.tabletop.application.service;

import com.qdlc.api.tabletop.domain.SessionRepository;
import com.qdlc.api.tabletop.domain.SessionStatus;
import com.qdlc.api.tabletop.domain.entity.Session;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@AllArgsConstructor
@Service
public class SessionConfirmationService {
  private final SessionRepository sessionRepository;

  @Transactional
  public void confirmIfReady(Long sessionId, long approvedCount) {
    Session session = sessionRepository.getByIdOrThrow(sessionId);
    if (session.getStatus() != SessionStatus.PROPOSED) return;
    if (approvedCount < session.getGame().getMinPlayers()) return;
    if (session.getSlot() != null
        && sessionRepository.existsBySlotAndSessionDateAndStatus(
            session.getSlot(), session.getSessionDate(), SessionStatus.CONFIRMED)) {
      return;
    }
    session.confirm();
    sessionRepository.save(session);
    cancelCompetingProposals(session);
    log.info("Session {} confirmed ({} approved)", sessionId, approvedCount);
  }

  /** Once a booked session confirms and takes the slot, competing proposals are canceled. */
  private void cancelCompetingProposals(Session confirmed) {
    if (confirmed.getSlot() == null) return;
    List<Session> losers =
        sessionRepository.findBySlotAndSessionDateAndStatus(
            confirmed.getSlot(), confirmed.getSessionDate(), SessionStatus.PROPOSED);
    if (losers.isEmpty()) return;
    losers.forEach(Session::cancel);
    sessionRepository.saveAll(losers);
    log.info(
        "Cancelled {} competing proposal(s) on slot {} at {}",
        losers.size(),
        confirmed.getSlot().getId(),
        confirmed.getSessionDate());
  }
}
