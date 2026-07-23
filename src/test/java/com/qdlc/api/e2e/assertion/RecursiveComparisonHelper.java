package com.qdlc.api.e2e.assertion;

import org.assertj.core.api.recursive.comparison.RecursiveComparisonConfiguration;

public final class RecursiveComparisonHelper {
    public static RecursiveComparisonConfiguration withoutId() {
        return RecursiveComparisonConfiguration.builder()
                .withIgnoredFields("id")
                .build();
    }
}
