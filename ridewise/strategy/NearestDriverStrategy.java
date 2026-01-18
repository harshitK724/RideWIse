package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;
import java.util.List;
import java.util.Optional;

public class NearestDriverStrategy implements RideMatchingStrategy {
    @Override
    public Optional<Driver> findDriver(Rider rider, List<Driver> availableDrivers) {
        if (availableDrivers.isEmpty()) return Optional.empty();

        Driver nearest = null;
        double minDistance = Double.MAX_VALUE;

        for (Driver driver : availableDrivers) {
            double distance = Math.sqrt(Math.pow(driver.getX() - rider.getX(), 2) + 
                                        Math.pow(driver.getY() - rider.getY(), 2));
            if (distance < minDistance) {
                minDistance = distance;
                nearest = driver;
            }
        }
        return Optional.ofNullable(nearest);
    }
}