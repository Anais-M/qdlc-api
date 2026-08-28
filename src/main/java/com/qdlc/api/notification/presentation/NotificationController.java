package com.qdlc.api.notification.presentation;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.notification.application.NotificationService;
import com.qdlc.api.notification.application.NotificationSseService;
import com.qdlc.api.notification.application.dto.NotificationResponseDto;
import com.qdlc.api.shared.security.CurrentUser;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {
  private final NotificationService notificationService;
  private final NotificationSseService notificationSseService;

  @GetMapping
  public PagedModel<NotificationResponseDto> list(@CurrentUser User user, Pageable pageable) {
    return notificationService.listForUser(user.getId(), pageable);
  }

  @PostMapping("/{id}/read")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void markRead(@CurrentUser User user, @PathVariable Long id) {
    notificationService.markRead(id, user.getId());
  }

  @GetMapping("/stream")
  public SseEmitter stream(@CurrentUser User user) {
    // With SseEmitter Content-Type: text/event-stream automatic with spring.
    return notificationSseService.subscribe(user.getId());
  }
}
