package com.qdlc.api.tabletop.presentation;

import com.qdlc.api.tabletop.presentation.dto.SessionDto;
import com.qdlc.api.tabletop.presentation.dto.SessionResponseDto;
import com.qdlc.api.shared.security.AuthUtils;
import com.qdlc.api.tabletop.application.SessionService;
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

  private final SessionService sessionService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public SessionResponseDto createSession(
      final @PathVariable Long gameId, final @RequestBody @Valid SessionDto sessionDto) {
    var currentUser = authUtils.getCurrentUser();
    log.info(
        "POST /api/games/{gameId}/sessions called with {} by user {}", gameId, currentUser.getId());
    return sessionService.createSession(sessionDto, gameId, currentUser);
  }
}
