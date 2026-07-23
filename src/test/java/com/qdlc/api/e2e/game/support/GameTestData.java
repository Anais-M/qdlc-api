package com.qdlc.api.e2e.game.support;

import com.qdlc.api.e2e.game.dto.GameRequest;

import java.util.ArrayList;

public final class GameTestData {
    public static GameRequest testGame() {
        return new GameRequest(
                "Test Game",
                "Test description",
                4,
                new ArrayList<>()
        );
    }

    public static GameRequest specificGame() {
        return new GameRequest(
                "Specific Game",
                "Specific description",
                3,
                new ArrayList<>()
        );
    }

    public static GameRequest originalGame() {
        return new GameRequest(
                "Original Game",
                "Original description",
                4,
                new ArrayList<>()
        );
    }

    public static GameRequest updatedGame() {
        return new GameRequest(
                "Updated Game",
                "Updated description",
                6,
                new ArrayList<>()
        );
    }

    public static GameRequest gameToDelete() {
        return new GameRequest(
                "Game to Delete",
                "Will be deleted",
                2,
                new ArrayList<>()
        );
    }

    public static GameRequest invalidGame() {
        return new GameRequest(
                "",
                "Invalid description",
                -1,
                new ArrayList<>()
        );
    }
}
