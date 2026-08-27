package com.qdlc.api.tabletop.application.service;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.tabletop.application.SessionMapper;
import com.qdlc.api.tabletop.application.dto.SessionResponseDto;
import com.qdlc.api.tabletop.application.port.in.RejectSessionUseCase;
import com.qdlc.api.tabletop.application.port.in.ValidateSessionUseCase;
import com.qdlc.api.tabletop.application.port.out.OrganizationAccessPort;
import com.qdlc.api.tabletop.domain.SessionRepository;
import com.qdlc.api.tabletop.domain.SessionStatus;
import com.qdlc.api.tabletop.domain.entity.Session;
import com.qdlc.api.tabletop.domain.exception.InvalidSessionException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Association-admin validation of booked sessions. Validating a PENDING session confirms it;
 * rejecting deletes it, which frees the slot (option A) and keeps the unique constraint intact.
 */
@Slf4j
@AllArgsConstructor
@Service
public class SessionValidationService implements ValidateSessionUseCase, RejectSessionUseCase {
  private final SessionRepository sessionRepository;
  private final OrganizationAccessPort organizationAccess;
  private final SessionMapper sessionMapper;

  @Override
  @Transactional
  public SessionResponseDto validate(Long sessionId, User admin) {
    log.info("Validating session {} by user {}", sessionId, admin.getId());
    Session session = sessionRepository.getByIdOrThrow(sessionId);
    ensureOrgAdmin(session, admin);
    session.validate();
    return sessionMapper.toResponseDto(sessionRepository.save(session));
  }

  @Override
  @Transactional
  public void reject(Long sessionId, User admin) {
    log.info("Rejecting session {} by user {}", sessionId, admin.getId());
    Session session = sessionRepository.getByIdOrThrow(sessionId);
    ensureOrgAdmin(session, admin);
    if (session.getStatus() != SessionStatus.PENDING) {
      throw new InvalidSessionException("Seule une session en attente peut être refusée");
    }
    sessionRepository.delete(session);
  }

  private void ensureOrgAdmin(Session session, User admin) {
    Organization org = session.getGame().getOrganization();
    if (org == null) {
      throw new InvalidSessionException("Cette session n'est pas rattachée à une association");
    }
    if (!organizationAccess.isOrganizationAdmin(admin.getId(), org.getId())) {
      throw new AccessDeniedException("Vous n'êtes pas administrateur de cette association");
    }
  }
}
