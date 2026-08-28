package com.qdlc.api.tabletop.application.service;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.application.GameMapper;
import com.qdlc.api.tabletop.application.GamePolicy;
import com.qdlc.api.tabletop.application.dto.GameResponseDto;
import com.qdlc.api.tabletop.application.dto.UpdateGameRequestDto;
import com.qdlc.api.tabletop.application.port.in.DeleteGameUseCase;
import com.qdlc.api.tabletop.application.port.in.GetGameQuery;
import com.qdlc.api.tabletop.application.port.in.ListGamesQuery;
import com.qdlc.api.tabletop.application.port.in.UpdateGameUseCase;
import com.qdlc.api.tabletop.domain.GameRepository;
import com.qdlc.api.tabletop.domain.GameStatus;
import com.qdlc.api.tabletop.domain.SessionRepository;
import com.qdlc.api.tabletop.domain.SessionStatus;
import com.qdlc.api.tabletop.domain.entity.Game;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Cohesive read + mutation use cases on the Game aggregate (list, get, update, delete). Game
 * creation lives in its own {@link CreateGameService} because it has distinct, heavier
 * dependencies.
 */
@Slf4j
@AllArgsConstructor
@Service
public class GameService
    implements ListGamesQuery, GetGameQuery, UpdateGameUseCase, DeleteGameUseCase {
  private final GameRepository gameRepository;
  private final SessionRepository sessionRepository;
  private final GameMapper gameMapper;
  private final GamePolicy gamePolicy;

  @Override
  @Transactional(readOnly = true)
  public PagedModel<GameResponseDto> getGames(Pageable pageable) {
    log.info("Fetching all open games");
    return new PagedModel<>(
        gameRepository.findAllByStatus(GameStatus.OPEN, pageable).map(gameMapper::toDto));
  }

  @Override
  @Transactional(readOnly = true)
  public GameResponseDto getGame(Long id) {
    log.info("Fetching game with ID {}", id);
    return gameMapper.toDto(gameRepository.getByIdOrThrow(id));
  }

  @Override
  @Transactional
  public GameResponseDto updateGame(Long id, UpdateGameRequestDto updateGameDto, User currentUser) {
    Game gameEntity = gameRepository.getByIdOrThrow(id);

    if (!gamePolicy.canEdit(currentUser, gameEntity)) {
      throw new AccessDeniedException("You are not allowed to modify this game");
    }

    gameEntity.update(
        updateGameDto.name(),
        updateGameDto.description(),
        updateGameDto.minPlayers(),
        updateGameDto.nbPlayers());

    log.info("Game updated: {}", gameEntity.getId());
    return gameMapper.toDto(gameEntity);
  }

  @Override
  @Transactional
  public void deleteGame(Long id, User currentUser) {
    Game game = gameRepository.getByIdOrThrow(id);

    if (!gamePolicy.canModerate(currentUser, game)) {
      throw new AccessDeniedException("Pas autorisé à supprimer cette partie");
    }

    boolean hasConfirmedSession =
        sessionRepository.existsByGameAndStatus(game, SessionStatus.CONFIRMED);
    if (hasConfirmedSession) {
      game.cancel();
    } else {
      gameRepository.delete(game);
    }
    // TODO: send notification
  }
}
