package com.qdlc.api.notification.application;

import com.qdlc.api.notification.application.dto.NotificationResponseDto;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@Component
public class NotificationSseService {
  private static final long TIMEOUT = Duration.ofMinutes(30).toMillis();

  private final Map<Integer, List<SseEmitter>> emitters = new ConcurrentHashMap<>();

  public SseEmitter subscribe(Integer userId) {
    SseEmitter emitter = new SseEmitter(TIMEOUT);
    // Create list if none exists.
    emitters.computeIfAbsent(userId, k -> new CopyOnWriteArrayList<>()).add(emitter);

    // nettoyage : on retire l'emitter
    emitter.onCompletion(() -> remove(userId, emitter));
    emitter.onTimeout(() -> remove(userId, emitter));
    emitter.onError(e -> remove(userId, emitter));
    return emitter;
  }

  public void push(Integer userId, NotificationResponseDto dto) {
    List<SseEmitter> userEmitters = emitters.get(userId);
    if (userEmitters == null) return;
    for (SseEmitter emitter : userEmitters) {
      try {
        emitter.send(SseEmitter.event().name("notification").data(dto));
      } catch (IOException e) {
        remove(userId, emitter);
      }
    }
  }

  private void remove(Integer userId, SseEmitter emitter) {
    List<SseEmitter> userEmitters = emitters.get(userId);
    if (userEmitters != null) {
      userEmitters.remove(emitter);
    }
  }
}
