package com.qdlc.api.tabletop.presentation;

import static org.springframework.data.domain.Sort.Direction.DESC;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.shared.security.CurrentUser;
import com.qdlc.api.tabletop.application.dto.CreateGameRequestDto;
import com.qdlc.api.tabletop.application.dto.GameResponseDto;
import com.qdlc.api.tabletop.application.dto.UpdateGameRequestDto;
import com.qdlc.api.tabletop.application.port.in.CreateGameUseCase;
import com.qdlc.api.tabletop.application.port.in.DeleteGameUseCase;
import com.qdlc.api.tabletop.application.port.in.GetGameQuery;
import com.qdlc.api.tabletop.application.port.in.ListGamesQuery;
import com.qdlc.api.tabletop.application.port.in.UpdateGameUseCase;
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
 * <p>This controller exposes endpoints to create, read, update, and delete games. It depends on the
 * fine-grained inbound use-case ports rather than a concrete service, and injects the current user
 * via {@code @CurrentUser}.
 *
 * <p>All endpoints are mapped under "/games". Logging is performed using Lombok's {@link
 * lombok.extern.slf4j.Slf4j}.
 */
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/games")
public class GameController {

  private final ListGamesQuery listGames;
  private final GetGameQuery getGame;
  private final CreateGameUseCase createGame;
  private final UpdateGameUseCase updateGame;
  private final DeleteGameUseCase deleteGame;

  /**
   * Retrieves a list of all games.
   *
   * @return a list of {@link GameResponseDto} representing all games.
   */
  @GetMapping
  public PagedModel<GameResponseDto> getGames(
      @PageableDefault(size = 20, sort = "createdAt", direction = DESC) Pageable pageable) {
    log.info("GET /api/games called");
    return listGames.getGames(pageable);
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
    return getGame.getGame(gameId);
  }

  /**
   * Creates a new game.
   *
   * @param gameDto the request DTO containing the game details.
   * @return a {@link GameResponseDto} representing the newly created game.
   */
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public GameResponseDto createGame(
      @CurrentUser User currentUser, final @RequestBody @Valid CreateGameRequestDto gameDto) {
    log.info("POST /api/games called with {} by user {}", gameDto, currentUser.getId());
    return createGame.createGame(gameDto, currentUser);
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
      @CurrentUser User currentUser,
      final @PathVariable Long gameId,
      final @RequestBody @Valid UpdateGameRequestDto updateGameDto) {
    log.info(
        "PUT /api/games/{} called with {} by user {}", gameId, updateGameDto, currentUser.getId());
    return updateGame.updateGame(gameId, updateGameDto, currentUser);
  }

  /**
   * Deletes a game by its ID.
   *
   * @param gameId the ID of the game to delete.
   */
  @DeleteMapping("/{gameId}")
  public void deleteGame(@CurrentUser User currentUser, final @PathVariable Long gameId) {
    log.info("DELETE /api/games/{} called by user {}", gameId, currentUser.getId());
    deleteGame.deleteGame(gameId, currentUser);
  }
}
