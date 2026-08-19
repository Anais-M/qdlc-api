package com.qdlc.api.service;

import com.qdlc.api.domain.dto.CreateGameRequestDto;
import com.qdlc.api.domain.dto.GameResponseDto;
import com.qdlc.api.domain.dto.UpdateGameRequestDto;
import com.qdlc.api.domain.entity.Game;
import com.qdlc.api.domain.entity.GameSystem;
import com.qdlc.api.domain.entity.User;
import com.qdlc.api.exception.GameNotFoundException;
import com.qdlc.api.exception.GameSystemNotFoundException;
import com.qdlc.api.mapper.GameMapper;
import com.qdlc.api.mapper.SessionMapper;
import com.qdlc.api.repository.GameRepository;
import com.qdlc.api.repository.GameSystemRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@AllArgsConstructor
@Service
public class GameService {
  private final GameRepository gameRepository;
  private final GameSystemRepository gameSystemRepository;
  private final GameMapper gameMapper;
  private final SessionMapper sessionMapper;

  private Game getGameById(Long id) {
    return gameRepository.findById(id).orElseThrow(() -> new GameNotFoundException(id));
  }

  private Game getOwnedGameById(Long id, User currentUser) {
    Game game = getGameById(id);
    if (!game.isOwnedBy(currentUser)) {
      throw new AccessDeniedException("You are not allowed to modify this game");
    }
    return game;
  }

  public PagedModel<GameResponseDto> getGames(Pageable pageable) {
    log.info("Fetching all games");
    return new PagedModel<>(gameRepository.findAll(pageable).map(gameMapper::toDto));
  }

  public GameResponseDto getGame(Long id) {
    log.info("Fetching game with ID {}", id);
    return gameMapper.toDto(getGameById(id));
  }

  @Transactional
  public GameResponseDto createGame(CreateGameRequestDto gameDto, User gameMaster) {
    log.info("Creating game: {}", gameDto);
    GameSystem system =
        gameSystemRepository
            .findById(gameDto.gameSystemId())
            .orElseThrow(() -> new GameSystemNotFoundException(gameDto.gameSystemId()));

    Game entity =
        Game.create(gameDto.name(), gameDto.description(), gameDto.nbPlayers(), gameMaster, system);

    if (gameDto.sessions() != null) {
      gameDto.sessions().forEach(dto -> entity.addSession(sessionMapper.toEntity(dto)));
    }

    Game savedGame = gameRepository.save(entity);
    log.info("Game created: {}", savedGame.getId());
    return gameMapper.toDto(savedGame);
  }

  @Transactional
  public GameResponseDto updateGame(Long id, UpdateGameRequestDto updateGameDto, User currentUser) {
    Game gameEntity = getOwnedGameById(id, currentUser);
    gameMapper.update(updateGameDto, gameEntity);

    if (updateGameDto.sessions() != null) {
      gameEntity.getSessions().clear();
      updateGameDto.sessions().forEach(dto -> gameEntity.addSession(sessionMapper.toEntity(dto)));
    }

    log.info("Game updated: {}", gameEntity.getId());
    return gameMapper.toDto(gameEntity);
  }

  @Transactional
  public void deleteGame(Long id, User currentUser) {
    Game game = getOwnedGameById(id, currentUser);
    if (game.hasPlayers()) {
      game.cancel();
    } else {
      gameRepository.delete(game);
    }
  }

  @Transactional
  public void signup(User player, Long gameId) {
    Game game = getGameById(gameId);
    game.registerPlayer(player);
  }
}
