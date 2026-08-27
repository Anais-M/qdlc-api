package com.qdlc.api.tabletop.application.service;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.domain.Slot;
import com.qdlc.api.tabletop.application.GamePolicy;
import com.qdlc.api.tabletop.application.SessionMapper;
import com.qdlc.api.tabletop.application.dto.BookSessionDto;
import com.qdlc.api.tabletop.application.dto.SessionResponseDto;
import com.qdlc.api.tabletop.application.port.in.BookSessionUseCase;
import com.qdlc.api.tabletop.application.port.out.SlotLookupPort;
import com.qdlc.api.tabletop.domain.GameRepository;
import com.qdlc.api.tabletop.domain.SessionRepository;
import com.qdlc.api.tabletop.domain.entity.Game;
import com.qdlc.api.tabletop.domain.entity.Session;
import com.qdlc.api.tabletop.domain.exception.SlotUnavailableException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Books an association session by reserving a game-table slot at a given date */
@Slf4j
@AllArgsConstructor
@Service
public class BookSessionService implements BookSessionUseCase {
  private final GameRepository gameRepository;
  private final SessionRepository sessionRepository;
  private final SlotLookupPort slotLookup;
  private final SessionMapper sessionMapper;
  private final GamePolicy gamePolicy;

  @Override
  @Transactional
  public SessionResponseDto book(BookSessionDto dto, Long gameId, User currentUser) {
    log.info("Booking session on game {} for slot {} at {}", gameId, dto.slotId(), dto.date());

    Game game = gameRepository.getByIdOrThrow(gameId);
    if (!gamePolicy.canEdit(currentUser, game)) {
      throw new AccessDeniedException("Vous ne pouvez pas modifier cette partie");
    }

    Slot slot = slotLookup.getById(dto.slotId());
    if (sessionRepository.existsBySlotAndSessionDate(slot, dto.date())) {
      throw new SlotUnavailableException(dto.slotId(), dto.date());
    }

    Session session = Session.book(game, slot, dto.date());
    Session saved = sessionRepository.save(session);

    log.info("Session {} booked on game {}", saved.getId(), gameId);
    return sessionMapper.toResponseDto(saved);
  }
}
