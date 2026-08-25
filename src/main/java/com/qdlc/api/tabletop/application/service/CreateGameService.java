package com.qdlc.api.tabletop.application.service;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.tabletop.application.GameMapper;
import com.qdlc.api.tabletop.application.SessionMapper;
import com.qdlc.api.tabletop.application.dto.CreateGameRequestDto;
import com.qdlc.api.tabletop.application.dto.GameResponseDto;
import com.qdlc.api.tabletop.application.port.in.CreateGameUseCase;
import com.qdlc.api.tabletop.application.port.out.OrganizationAccessPort;
import com.qdlc.api.tabletop.application.port.out.OrganizationLookupPort;
import com.qdlc.api.tabletop.domain.GameRepository;
import com.qdlc.api.tabletop.domain.GameSystemRepository;
import com.qdlc.api.tabletop.domain.entity.Game;
import com.qdlc.api.tabletop.domain.entity.GameSystem;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@AllArgsConstructor
@Service
public class CreateGameService implements CreateGameUseCase {
  private final GameRepository gameRepository;
  private final GameSystemRepository gameSystemRepository;
  private final GameMapper gameMapper;
  private final SessionMapper sessionMapper;
  private final OrganizationAccessPort organizationAccess;
  private final OrganizationLookupPort organizationLookup;

  @Override
  @Transactional
  public GameResponseDto createGame(CreateGameRequestDto gameDto, User gameMaster) {
    log.info("Creating game: {}", gameDto);

    GameSystem system = gameSystemRepository.getByIdOrThrow(gameDto.gameSystemId());
    Game entity;
    if (gameDto.organizationId() != null) {
      boolean isGM =
          organizationAccess.canCreateGameFor(gameMaster.getId(), gameDto.organizationId());
      if (!isGM) {
        throw new AccessDeniedException("Pas autorisé à créer une partie pour l'association");
      }
      Organization organization = organizationLookup.getById(gameDto.organizationId());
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
}
