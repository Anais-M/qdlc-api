package com.qdlc.api.tabletop.presentation;

import com.qdlc.api.shared.security.AuthUtils;
import com.qdlc.api.tabletop.application.dto.BookSessionDto;
import com.qdlc.api.tabletop.application.dto.SessionDto;
import com.qdlc.api.tabletop.application.dto.SessionResponseDto;
import com.qdlc.api.tabletop.application.port.in.BookSessionUseCase;
import com.qdlc.api.tabletop.application.port.in.CreateSessionUseCase;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/games/{gameId}/sessions")
public class SessionController {
  private final AuthUtils authUtils;

  private final CreateSessionUseCase createSession;

  private final BookSessionUseCase bookSession;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public SessionResponseDto createSession(
      final @PathVariable Long gameId, final @RequestBody @Valid SessionDto sessionDto) {
    var currentUser = authUtils.getCurrentUser();
    log.info(
        "POST /api/games/{gameId}/sessions called with {} by user {}", gameId, currentUser.getId());
    return createSession.createSession(sessionDto, gameId, currentUser);
  }

  @PostMapping("/booking")
  @ResponseStatus(HttpStatus.CREATED)
  public SessionResponseDto bookSession(
      final @PathVariable Long gameId, final @RequestBody @Valid BookSessionDto dto) {
    var currentUser = authUtils.getCurrentUser();
    log.info(
        "POST /api/games/{}/sessions/booking called with {} by user {}",
        gameId,
        dto,
        currentUser.getId());
    return bookSession.book(dto, gameId, currentUser);
  }
}
