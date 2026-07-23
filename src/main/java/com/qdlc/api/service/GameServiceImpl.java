package com.qdlc.api.service;

import com.qdlc.api.domain.dto.CreateGameRequestDto;
import com.qdlc.api.domain.dto.GameResponseDto;
import com.qdlc.api.domain.dto.SessionDto;
import com.qdlc.api.domain.dto.UpdateGameRequestDto;
import com.qdlc.api.domain.entity.Game;
import com.qdlc.api.domain.entity.User;
import com.qdlc.api.exception.GameNotFoundException;
import com.qdlc.api.mapper.GameMapper;
import com.qdlc.api.mapper.SessionMapper;
import com.qdlc.api.repository.GameRepository;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@AllArgsConstructor
@Service
public class GameServiceImpl implements GameService {
  private final GameRepository gameRepository;
  private final GameMapper gameMapper;
  private final SessionMapper sessionMapper;

  private Game getGameById(Long id) {
    return gameRepository.findById(id).orElseThrow(() -> new GameNotFoundException(id));
  }

  @Override
  public List<GameResponseDto> getGames() {
    log.info("Fetching all games");
    return gameRepository.findAll()
            .stream()
            .map(gameMapper::toDto)
            .toList();
  }

  @Override
  public GameResponseDto getGame(Long id) {
    log.info("Fetching game with ID {}", id);
    return gameMapper.toDto(getGameById(id));
  }

  @Transactional
  @Override
  public GameResponseDto createGame(CreateGameRequestDto gameDto, User gameMaster) {
    log.info("Creating game: {}", gameDto);
    Game entity = gameMapper.toEntity(gameDto, gameMaster);
    List<SessionDto> sessions = gameDto.sessions();

    // entity.setGameMaster(gameMaster);
    Game savedGame = gameRepository.save(entity);
    log.info("Game created: {}", savedGame.getId());
    return gameMapper.toDto(savedGame);
  }

  @Transactional
  @Override
  public GameResponseDto updateGame(Long id, UpdateGameRequestDto updateGameDto) {
    Game gameEntity = getGameById(id);
    gameMapper.update(updateGameDto, gameEntity);
    if (updateGameDto.sessions() != null) {
      gameEntity.getSessions().clear();
      gameEntity.getSessions().addAll(
              sessionMapper.toEntityList(updateGameDto.sessions(), gameEntity)
      );
    }
    log.info("Game updated: {}", gameEntity.getId());
    return gameMapper.toDto(gameEntity);
  }

  @Transactional
  @Override
  public void deleteGame(Long id) {
    gameRepository.delete(getGameById(id));
    log.info("Game deleted: {}", id);
  }
}
