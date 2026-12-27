package com.luv2code.designpatterns.structural.flyweight;

/**
 * Role: Flyweight
 * Holds the shared (intrinsic) look for one category of tour stop.
 * One instance per category is shared by every stop in that category.
 */
public record StopStyle(
        StopCategory category,
        String color,
        String icon
) {

    /**
     * Draw a stop using the shared style plus the stop's own (extrinsic) state
     */
    public void draw(String name, double latitude, double longitude) {
        System.out.println("- [" + category + "] " + name
                + " | " + latitude + ", " + longitude
                + " | " + icon + ", " + color);
    }
}
