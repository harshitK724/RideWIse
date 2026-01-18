package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;

public class DefaultFareStrategy implements FareStrategy {
    private static final double RATE_PER_UNIT = 10.0;

    @Override
    public double calculateFare(Ride ride) {
        double distance = Math.sqrt(
            Math.pow(ride.getDriver().getX() - ride.getRider().getX(), 2) + 
            Math.pow(ride.getDriver().getY() - ride.getRider().getY(), 2)
        );
        return distance * RATE_PER_UNIT;
    }
}