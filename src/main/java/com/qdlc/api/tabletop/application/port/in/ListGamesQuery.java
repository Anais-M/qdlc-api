package com.qdlc.api.tabletop.application.port.in;

import com.qdlc.api.tabletop.application.dto.GameResponseDto;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;

public interface ListGamesQuery {
  PagedModel<GameResponseDto> getGames(Pageable pageable);
}
