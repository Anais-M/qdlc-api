package com.qdlc.api.controller;

import static org.springframework.data.domain.Sort.Direction.DESC;

import com.qdlc.api.domain.dto.CreateGameRequestDto;
import com.qdlc.api.domain.dto.GameResponseDto;
import com.qdlc.api.domain.dto.UpdateGameRequestDto;
import com.qdlc.api.security.AuthUtils;
import com.qdlc.api.service.GameService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for managing games in the TTRPG Booking App.
 *
 * <p>This controller exposes endpoints to create, read, update, and delete games. It uses {@link
 * GameService} for business logic and {@link AuthUtils} to retrieve information about the currently
 * authenticated user.
 *
 * <p>All endpoints are mapped under "/games". Logging is performed using Lombok's {@link
 * lombok.extern.slf4j.Slf4j}.
 */
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/games")
public class GameController {

  /** Service handling game-related business logic. */
  private final GameService gameService;

  /** Utility for retrieving the currently authenticated user. */
  private final AuthUtils authUtils;

  /**
   * Retrieves a list of all games.
   *
   * @return a list of {@link GameResponseDto} representing all games.
   */
  @GetMapping
  public PagedModel<GameResponseDto> getGames(
      @PageableDefault(size = 20, sort = "createdAt", direction = DESC) Pageable pageable) {
    log.info("GET /api/games called");
    return gameService.getGames(pageable);
  }

  /**
   * Retrieves a specific game by its ID.
   *
   * @param gameId the ID of the game to retrieve.
   * @return a {@link GameResponseDto} representing the requested game.
   */
  @GetMapping("/{gameId}")
  public GameResponseDto getGame(final @PathVariable Long gameId) {
    log.info("GET /api/games/{} called", gameId);
    return gameService.getGame(gameId);
  }

  @PostMapping("/{gameId}/signup")
  public void gameSignup(final @PathVariable Long gameId) {
    var currentUser = authUtils.getCurrentUser();
    gameService.signup(currentUser, gameId);
  }

  /**
   * Creates a new game.
   *
   * @param gameDto the request DTO containing the game details.
   * @return a {@link GameResponseDto} representing the newly created game.
   */
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public GameResponseDto createGame(final @RequestBody @Valid CreateGameRequestDto gameDto) {
    var currentUser = authUtils.getCurrentUser();
    log.info("POST /api/games called with {} by user {}", gameDto, currentUser.getId());
    return gameService.createGame(gameDto, currentUser);
  }

  /**
   * Updates an existing game by its ID.
   *
   * @param gameId the ID of the game to update.
   * @param updateGameDto the request DTO containing the updated game details.
   * @return a {@link GameResponseDto} representing the updated game.
   */
  @PutMapping("/{gameId}")
  public GameResponseDto updateGame(
      final @PathVariable Long gameId,
      final @RequestBody @Valid UpdateGameRequestDto updateGameDto) {
    var currentUser = authUtils.getCurrentUser();
    log.info(
        "PUT /api/games/{} called with {} by user {}", gameId, updateGameDto, currentUser.getId());
    return gameService.updateGame(gameId, updateGameDto, currentUser);
  }

  /**
   * Deletes a game by its ID.
   *
   * @param gameId the ID of the game to delete.
   */
  @DeleteMapping("/{gameId}")
  public void deleteGame(final @PathVariable Long gameId) {
    var currentUser = authUtils.getCurrentUser();
    log.info("DELETE /api/games/{} called by user {}", gameId, currentUser.getId());
    gameService.deleteGame(gameId, currentUser);
  }
}
