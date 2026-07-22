package com.qdlc.api.domain.dto;

import java.util.List;
import lombok.Builder;

/**
 * Data Transfer Object (DTO) representing a game.
 *
 * <p>Instances of this record can be created using the Lombok
 * {@link Builder} pattern.</p>
 *
 * @param id          Unique identifier of the game
 * @param name        Name of the game
 * @param description Detailed description of the game
 * @param nbPlayers   Number of players supported by the game
 * @param sessions    List of sessions associated with the game
 *
 */
@Builder
public record GameResponseDto(
        Long id,
        String name,
        String description,
        Integer nbPlayers,
        List<SessionDto> sessions
) {
}
