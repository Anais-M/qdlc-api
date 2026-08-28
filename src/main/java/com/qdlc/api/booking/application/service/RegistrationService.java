package com.qdlc.api.booking.application.service;

import com.qdlc.api.booking.application.exception.AlreadyRegisteredException;
import com.qdlc.api.booking.application.exception.NotRegisteredException;
import com.qdlc.api.booking.application.port.in.ApproveRegistrationUseCase;
import com.qdlc.api.booking.application.port.in.RegisterToSessionUseCase;
import com.qdlc.api.booking.application.port.in.RejectRegistrationUseCase;
import com.qdlc.api.booking.application.port.in.UnregisterFromSessionUseCase;
import com.qdlc.api.booking.application.port.out.SessionConfirmationPort;
import com.qdlc.api.booking.application.port.out.SessionLookupPort;
import com.qdlc.api.booking.domain.Registration;
import com.qdlc.api.booking.domain.RegistrationRepository;
import com.qdlc.api.booking.domain.enums.RegistrationStatus;
import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.domain.entity.Session;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@AllArgsConstructor
@Service
public class RegistrationService
    implements RegisterToSessionUseCase,
        UnregisterFromSessionUseCase,
        ApproveRegistrationUseCase,
        RejectRegistrationUseCase {
  private final RegistrationRepository registrationRepository;
  private final SessionLookupPort sessionLookup;
  private final SessionConfirmationPort sessionConfirmation;

  @Override
  @Transactional
  public void register(User player, Long sessionId) {
    Session session = sessionLookup.getById(sessionId);

    Registration reg = registrationRepository.findBySessionAndPlayer(session, player).orElse(null);

    if (reg != null && reg.isActive()) {
      throw new AlreadyRegisteredException(session.getId(), player.getId());
    }

    long approved =
        registrationRepository.countBySessionAndStatus(session, RegistrationStatus.APPROVED);
    session.ensureCanRegister(approved);

    if (reg != null) {
      reg.reopen(); // CANCELLED/REJECTED
    } else {
      reg = Registration.create(player, session);
    }
    registrationRepository.save(reg);
    log.info("Player {} registered (PENDING) on session {}", player.getId(), sessionId);
  }

  @Override
  @Transactional
  public void unregister(User player, Long sessionId) {
    Registration reg =
        registrationRepository
            .findBySessionIdAndPlayerAndStatusIn(sessionId, player, RegistrationStatus.ACTIVE)
            .orElseThrow(() -> new NotRegisteredException(sessionId, player.getId()));
    reg.cancel();
    registrationRepository.save(reg);
  }

  @Override
  @Transactional
  public void approve(Long registrationId, User gameMaster) {
    Registration reg = registrationRepository.getByIdOrThrow(registrationId);
    Session session = reg.getSession();
    if (!session.getGame().isOwnedBy(gameMaster)) {
      throw new AccessDeniedException("Seul le MJ peut approuver une inscription");
    }
    reg.approve();
    long approved =
        registrationRepository.countBySessionAndStatus(session, RegistrationStatus.APPROVED);
    sessionConfirmation.confirmIfReady(session.getId(), approved);
    log.info("Registration {} approved on session {}", registrationId, session.getId());
  }

  @Override
  @Transactional
  public void reject(Long registrationId, User gameMaster) {
    Registration reg = registrationRepository.getByIdOrThrow(registrationId);
    Session session = reg.getSession();
    if (!session.getGame().isOwnedBy(gameMaster)) {
      throw new AccessDeniedException("Seul le MJ peut refuser une inscription");
    }
    reg.reject();
    registrationRepository.save(reg);
    log.info("Registration {} rejected on session {}", registrationId, session.getId());
  }
}
