package com.qdlc.api.e2e.game.support;

import com.qdlc.api.e2e.game.dto.GameRequest;
import java.util.ArrayList;

public final class GameTestData {
  public static GameRequest testGame(Long gameSystemId) {
    return new GameRequest("Test Game", gameSystemId, "Test description", 4, new ArrayList<>());
  }

  public static GameRequest specificGame(Long gameSystemId) {
    return new GameRequest(
        "Specific Game", gameSystemId, "Specific description", 3, new ArrayList<>());
  }

  public static GameRequest originalGame(Long gameSystemId) {
    return new GameRequest(
        "Original Game", gameSystemId, "Original description", 4, new ArrayList<>());
  }

  public static GameRequest updatedGame(Long gameSystemId) {
    return new GameRequest(
        "Updated Game", gameSystemId, "Updated description", 6, new ArrayList<>());
  }

  public static GameRequest gameToDelete(Long gameSystemId) {
    return new GameRequest("Game to Delete", gameSystemId, "Will be deleted", 2, new ArrayList<>());
  }

  public static GameRequest invalidGame() {
    return new GameRequest("", null, "Invalid description", -1, new ArrayList<>());
  }
}
