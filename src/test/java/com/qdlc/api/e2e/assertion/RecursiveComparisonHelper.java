package com.qdlc.api.e2e.assertion;

import org.assertj.core.api.recursive.comparison.RecursiveComparisonConfiguration;

public final class RecursiveComparisonHelper {
  public static RecursiveComparisonConfiguration withoutId() {
    return RecursiveComparisonConfiguration.builder().withIgnoredFields("id").build();
  }

  /**
   * Ignores {@code id} and every field where the request and response shapes diverge, so only the
   * shared fields ({@code name}, {@code description}, {@code nbPlayers}) take part in the
   * comparison: the request carries {@code gameSystemId} / {@code minPlayers} / {@code
   * organizationId} while the response carries {@code gameSystem} / {@code sessions}.
   */
  public static RecursiveComparisonConfiguration withoutIdAndGameSystem() {
    return RecursiveComparisonConfiguration.builder()
        .withIgnoredFields(
            "id", "gameSystemId", "gameSystem", "sessions", "minPlayers", "organizationId")
        .build();
  }
}
