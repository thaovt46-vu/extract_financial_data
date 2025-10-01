package com.fna.api.util;

import java.util.*;

public class FinancialDataComparator {
    public static List<String> compare(Map<String, Object> expected, Map<String, Object> actual) {
       // List<String> mismatches = new ArrayList<>();
        List<String> results = new ArrayList<>();
        for (Map.Entry<String, Object> entry : expected.entrySet()) {
            String key = entry.getKey();
            Object expectedValue = entry.getValue();
            Object actualValue = actual.get(key);

            // ✅ Skip if expected == actual
            // if (Objects.equals(expectedValue, actualValue))
            // continue;

            // ✅ Skip if expected = 0 and actual = null
            if ((expectedValue instanceof Number)
                    && ((Number) expectedValue).doubleValue() == 0.0
                    && actualValue == null) {
                continue;
            }
            // ✅ Nếu match thì add vào matches
            if (Objects.equals(expectedValue, actualValue)) {
                results.add(String.format(
                        "✅ Field [%s] → expected: %s, actual: %s",
                        key, expectedValue, actualValue));
                        continue;
            }

                    results.add(String.format(
                            "❌ Field [%s] → expected: %s, actual: %s",
                            key, expectedValue, actualValue));
                

        }
        return results;
    }
}
