package com.luv2code.designpatterns.structural.flyweight;

import java.util.ArrayList;
import java.util.List;

/**
 * Role: Client
 *
 * Adds sightseeing stops to a tourism map of Philadelphia, then draws them.
 * Stops in the same category share one StopStyle from the factory.
 */
public class MainApp {

    public static void main(String[] args) {

        // Create the factory (creates and caches the shared stop styles)
        StopStyleFactory stopStyleFactory = new StopStyleFactory();

        // Add stops to the map: each stop asks the factory for its style
        System.out.println("Adding stops to the tourism map");
        List<TourStop> tourStops = new ArrayList<>();

        tourStops.add(new TourStop("Independence Hall", 39.9489, -75.1502,
                stopStyleFactory.getStopStyle(StopCategory.HISTORIC_SITE)));
        tourStops.add(new TourStop("Liberty Bell", 39.9496, -75.1503,
                stopStyleFactory.getStopStyle(StopCategory.HISTORIC_SITE)));
        tourStops.add(new TourStop("Franklin Institute", 39.9582, -75.1731,
                stopStyleFactory.getStopStyle(StopCategory.MUSEUM)));
        tourStops.add(new TourStop("Rittenhouse Square", 39.9496, -75.1718,
                stopStyleFactory.getStopStyle(StopCategory.PARK)));
        tourStops.add(new TourStop("Philadelphia Museum of Art", 39.9656, -75.1809,
                stopStyleFactory.getStopStyle(StopCategory.MUSEUM)));

        System.out.println();

        // Draw the map: each stop passes its own name and location to the shared style
        System.out.println("Drawing the tourism map");
        for (TourStop tourStop : tourStops) {
            tourStop.draw();
        }

        System.out.println();

        // Show the sharing: many stops, only a few stop styles
        System.out.println("=== Map Summary ===");
        System.out.println("Tour stops  : " + tourStops.size());
        System.out.println("Stop styles : " + stopStyleFactory.getStopStyleCount());

        // Same category returns the same object (identity check with ==)
        StopStyle firstMuseum = stopStyleFactory.getStopStyle(StopCategory.MUSEUM);
        StopStyle secondMuseum = stopStyleFactory.getStopStyle(StopCategory.MUSEUM);
        System.out.println("Same Museum stop style? " + (firstMuseum == secondMuseum));
    }
}
