package com.qdlc.api.e2e.game.support;

import com.qdlc.api.e2e.game.dto.GameRequest;

public final class GameTestData {
  public static GameRequest testGame(Long gameSystemId) {
    return new GameRequest("Test Game", gameSystemId, "Test description", 2, 4, null);
  }

  public static GameRequest specificGame(Long gameSystemId) {
    return new GameRequest("Specific Game", gameSystemId, "Specific description", 2, 3, null);
  }

  public static GameRequest originalGame(Long gameSystemId) {
    return new GameRequest("Original Game", gameSystemId, "Original description", 2, 4, null);
  }

  public static GameRequest updatedGame(Long gameSystemId) {
    return new GameRequest("Updated Game", gameSystemId, "Updated description", 2, 6, null);
  }

  public static GameRequest gameToDelete(Long gameSystemId) {
    return new GameRequest("Game to Delete", gameSystemId, "Will be deleted", 1, 2, null);
  }

  public static GameRequest invalidGame() {
    return new GameRequest("", null, "Invalid description", -1, -1, null);
  }
}
