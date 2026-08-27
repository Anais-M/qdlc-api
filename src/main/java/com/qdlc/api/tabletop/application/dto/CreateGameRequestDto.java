package com.qdlc.api.tabletop.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * Data Transfer Object (DTO) used for creating a new game.
 *
 * @param name Name of the game. Cannot be blank and maximum 100 characters.
 * @param description Optional description of the game, maximum 500 characters.
 * @param nbPlayers Number of players supported by the game. Must be positive and not null.
 */
public record CreateGameRequestDto(
    @NotBlank(message = "Game name cannot be blank")
        @Size(
            max = GameRequestConstants.MAX_NAME_LENGTH,
            message = "Game name must be at most 100 characters")
        String name,
    @NotNull(message = "Game needs associated game system") Long gameSystemId,
    @Size(
            max = GameRequestConstants.MAX_DESCRIPTION_LENGTH,
            message = "Description must be at most 500 characters")
        String description,
    @NotNull(message = "Number of min players is required")
        @Positive(message = "Number of min players must be positive")
        Integer minPlayers,
    @NotNull(message = "Number of players is required")
        @Positive(message = "Number of players must be positive")
        Integer nbPlayers,
    Long organizationId) {
  /** Constants. */
  public static final class GameRequestConstants {
    public static final int MAX_NAME_LENGTH = 100;
    public static final int MAX_DESCRIPTION_LENGTH = 500;
  }
}
