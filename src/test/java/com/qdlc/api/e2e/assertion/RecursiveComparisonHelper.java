package com.qdlc.api.e2e.assertion;

import org.assertj.core.api.recursive.comparison.RecursiveComparisonConfiguration;

public final class RecursiveComparisonHelper {
  public static RecursiveComparisonConfiguration withoutId() {
    return RecursiveComparisonConfiguration.builder().withIgnoredFields("id").build();
  }

  /**
   * Ignores {@code id} plus the system fields: the request carries {@code gameSystemId} (a Long)
   * while the response carries {@code gameSystem} (an object), so neither can take part in a
   * field-by-field comparison of the shared fields.
   */
  public static RecursiveComparisonConfiguration withoutIdAndGameSystem() {
    return RecursiveComparisonConfiguration.builder()
        .withIgnoredFields("id", "gameSystemId", "gameSystem")
        .build();
  }
}
