package com.luv2code.designpatterns.structural.flyweight;

/**
 * Role: Context
 * One sightseeing stop on the tourism map.
 * Stores its own (extrinsic) state and shares a StopStyle with other stops.
 */
public class TourStop {

    // Extrinsic state: unique to each stop
    private final String name;
    private final double latitude;
    private final double longitude;

    // Shared flyweight: a reference to the object that holds the intrinsic state
    private final StopStyle stopStyle;

    public TourStop(String name, double latitude, double longitude, StopStyle stopStyle) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.stopStyle = stopStyle;
    }

    /**
     * Draw this stop by passing its own state to the shared flyweight
     */
    public void draw() {
        stopStyle.draw(name, latitude, longitude);
    }
}
