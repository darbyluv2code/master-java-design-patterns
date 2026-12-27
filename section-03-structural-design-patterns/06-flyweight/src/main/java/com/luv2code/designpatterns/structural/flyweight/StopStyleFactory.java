package com.luv2code.designpatterns.structural.flyweight;

import java.util.HashMap;
import java.util.Map;

/**
 * Role: Flyweight Factory
 * Creates stop styles and caches them by category.
 * Returns the shared instance if the category was requested before.
 */
public class StopStyleFactory {

    // Cache of shared stop styles, one per category
    private final Map<StopCategory, StopStyle> stopStyles = new HashMap<>();

    /**
     * Return the shared stop style for the category, creating it on first use
     */
    public StopStyle getStopStyle(StopCategory category) {

        StopStyle stopStyle = stopStyles.get(category);

        // Create the stop style only the first time it is requested
        if (stopStyle == null) {
            stopStyle = createStopStyle(category);
            stopStyles.put(category, stopStyle);
            System.out.println("[Factory] Created stop style: " + category);
        }

        return stopStyle;
    }

    /**
     * Number of stop styles created so far
     */
    public int getStopStyleCount() {
        return stopStyles.size();
    }

    private StopStyle createStopStyle(StopCategory category) {

        return switch (category) {
            case HISTORIC_SITE -> new StopStyle(category, "brown", "columns");
            case MUSEUM -> new StopStyle(category, "blue", "picture-frame");
            case PARK -> new StopStyle(category, "green", "tree");
        };
    }
}
