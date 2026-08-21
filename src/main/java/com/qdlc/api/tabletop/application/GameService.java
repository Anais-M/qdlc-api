package com.qdlc.api.tabletop.application;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.organisation.domain.OrganizationRepository;
import com.qdlc.api.tabletop.application.dto.CreateGameRequestDto;
import com.qdlc.api.tabletop.application.dto.GameResponseDto;
import com.qdlc.api.tabletop.application.dto.UpdateGameRequestDto;
import com.qdlc.api.tabletop.domain.GameRepository;
import com.qdlc.api.tabletop.domain.GameStatus;
import com.qdlc.api.tabletop.domain.GameSystemRepository;
import com.qdlc.api.tabletop.domain.entity.Game;
import com.qdlc.api.tabletop.domain.entity.GameSystem;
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
  private final OrganizationAccess organizationAccess;
  private final OrganizationRepository organizationRepository;

  private Game getOwnedGameById(Long id, User currentUser) {
    Game game = gameRepository.getByIdOrThrow(id);
    if (!game.isOwnedBy(currentUser)) {
      throw new AccessDeniedException("You are not allowed to modify this game");
    }
    return game;
  }

  public PagedModel<GameResponseDto> getGames(Pageable pageable) {
    log.info("Fetching all open games");
    return new PagedModel<>(gameRepository
            .findAllByStatus(GameStatus.OPEN, pageable)
            .map(gameMapper::toDto));
  }

  public GameResponseDto getGame(Long id) {
    log.info("Fetching game with ID {}", id);
    return gameMapper.toDto(gameRepository.getByIdOrThrow(id));
  }

  @Transactional
  public GameResponseDto createGame(CreateGameRequestDto gameDto, User gameMaster) {
    log.info("Creating game: {}", gameDto);

    GameSystem system = gameSystemRepository.getByIdOrThrow(gameDto.gameSystemId());
    Organization organization = null;
    Game entity;
    if (gameDto.organizationId() != null) {
      boolean isGM =
          organizationAccess.canCreateGameFor(gameMaster.getId(), gameDto.organizationId());
      if (!isGM) {
        throw new AccessDeniedException("Pas autorisé à créer une partie pour l'association");
      }
      organization = organizationRepository.getByIdOrThrow(gameDto.organizationId());
      entity =
          Game.createForOrganization(
              gameDto.name(),
              gameDto.description(),
              gameDto.nbPlayers(),
              gameMaster,
              system,
              organization);

    } else {
      entity =
          Game.createPublic(
              gameDto.name(), gameDto.description(), gameDto.nbPlayers(), gameMaster, system);
    }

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
    Game game = gameRepository.getByIdOrThrow(id);
    Organization organization = game.getOrganization();

    boolean isAdmin =
        organization != null
            && organizationAccess.isOrganizationAdmin(currentUser.getId(), organization.getId());

    if (game.isOwnedBy(currentUser) || isAdmin) {
      if (game.hasPlayers()) {
        game.cancel();
      } else {
        gameRepository.delete(game);
      }
      return;
    }
    throw new AccessDeniedException("Pas autorisé à supprimer cette partie");
  }
}
