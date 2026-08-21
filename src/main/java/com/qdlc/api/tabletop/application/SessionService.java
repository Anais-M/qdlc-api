package com.qdlc.api.tabletop.application;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.application.dto.SessionDto;
import com.qdlc.api.tabletop.application.dto.SessionResponseDto;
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
 * Handles session-related business logic. A session always belongs to a game, so creating one
 * requires loading the parent game and checking that the caller owns it.
 */
@Slf4j
@AllArgsConstructor
@Service
public class SessionService {

  private final GameRepository gameRepository;
  private final SessionRepository sessionRepository;
  private final SessionMapper sessionMapper;
  private final GamePolicy gamePolicy;

  /**
   * Creates a session on an existing game owned by the current user.
   *
   * @param sessionDto session data coming from the request
   * @param gameId id of the parent game
   * @param currentUser the authenticated user attempting the creation
   * @return the created session, including its generated id
   */
  @Transactional
  public SessionResponseDto createSession(SessionDto sessionDto, Long gameId, User currentUser) {
    log.info("Creating session on game {}: {}", gameId, sessionDto);

    Game game = gameRepository.getByIdOrThrow(gameId);
    if (!gamePolicy.canEdit(currentUser, game)) {
      throw new AccessDeniedException("Vous ne pouvez pas modifier cette partie");
    }

    Session session = sessionMapper.toEntity(sessionDto);
    game.addSession(session);
    Session saved = sessionRepository.save(session);

    log.info("Session {} created on game {}", saved.getId(), gameId);
    return sessionMapper.toResponseDto(saved);
  }
}
