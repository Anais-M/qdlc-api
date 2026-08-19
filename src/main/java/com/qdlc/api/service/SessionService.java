package com.qdlc.api.service;

import com.qdlc.api.domain.dto.SessionDto;
import com.qdlc.api.domain.dto.SessionResponseDto;
import com.qdlc.api.domain.entity.Game;
import com.qdlc.api.domain.entity.Session;
import com.qdlc.api.domain.entity.User;
import com.qdlc.api.exception.GameNotFoundException;
import com.qdlc.api.exception.InvalidSessionException;
import com.qdlc.api.mapper.SessionMapper;
import com.qdlc.api.repository.GameRepository;
import com.qdlc.api.repository.SessionRepository;
import java.time.LocalDateTime;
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

  // Dependencies of the bean: injected once via the constructor (@AllArgsConstructor).
  private final GameRepository gameRepository;
  private final SessionRepository sessionRepository;
  private final SessionMapper sessionMapper;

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

    Game game = getOwnedGame(gameId, currentUser);
    requireFutureStart(sessionDto.sessionStartAt());

    Session session = sessionMapper.toEntity(sessionDto);
    game.addSession(session);
    Session saved = sessionRepository.save(session);

    log.info("Session {} created on game {}", saved.getId(), gameId);
    return sessionMapper.toResponseDto(saved);
  }

  /**
   * Loads a game and enforces that {@code currentUser} is its game master.
   *
   * @throws GameNotFoundException if the game does not exist
   * @throws AccessDeniedException if the user is not the owner
   */
  private Game getOwnedGame(Long gameId, User currentUser) {
    Game game =
        gameRepository.findById(gameId).orElseThrow(() -> new GameNotFoundException(gameId));
    if (!game.isOwnedBy(currentUser)) {
      throw new AccessDeniedException("Vous ne pouvez pas modifier cette partie");
    }
    return game;
  }

  /** Rejects a session scheduled in the past. */
  private void requireFutureStart(LocalDateTime startAt) {
    if (startAt.isBefore(LocalDateTime.now())) {
      throw new InvalidSessionException("La session doit être planifiée dans le futur");
    }
  }
}
