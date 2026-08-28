package com.qdlc.api.tabletop.application.service;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.application.GamePolicy;
import com.qdlc.api.tabletop.application.SessionMapper;
import com.qdlc.api.tabletop.application.dto.SessionDto;
import com.qdlc.api.tabletop.application.dto.SessionResponseDto;
import com.qdlc.api.tabletop.application.port.in.CreateSessionUseCase;
import com.qdlc.api.tabletop.domain.GameRepository;
import com.qdlc.api.tabletop.domain.SessionRepository;
import com.qdlc.api.tabletop.domain.entity.Game;
import com.qdlc.api.tabletop.domain.entity.Session;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Creates a session on an existing game. A session always belongs to a game, so creating one
 * requires loading the parent game and checking that the caller may edit it.
 */
@Slf4j
@AllArgsConstructor
@Service
public class CreateSessionService implements CreateSessionUseCase {
  private final GameRepository gameRepository;
  private final SessionRepository sessionRepository;
  private final SessionMapper sessionMapper;
  private final GamePolicy gamePolicy;

  @Override
  @Transactional
  public SessionResponseDto createSession(SessionDto sessionDto, Long gameId, User currentUser) {
    log.info("Creating session on game {}: {}", gameId, sessionDto);

    Game game = gameRepository.getByIdOrThrow(gameId);
    if (!gamePolicy.canEdit(currentUser, game)) {
      throw new AccessDeniedException("Vous ne pouvez pas modifier cette partie");
    }

    Session session =
        Session.createOpenSession(game, sessionDto.sessionStartAt(), sessionDto.location());
    Session saved = sessionRepository.save(session);

    log.info("Session {} created on game {}", saved.getId(), gameId);
    return sessionMapper.toResponseDto(saved);
  }
}
