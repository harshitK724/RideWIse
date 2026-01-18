package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.strategy.*;
import com.airtribe.ridewise.exception.NoDriverAvailableException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class RideService {
    private Map<String, Ride> rides = new HashMap<>();
    private RideMatchingStrategy matchingStrategy;
    private FareStrategy fareStrategy;

    // Strategies injected via constructor (DIP)
    public RideService(RideMatchingStrategy matchingStrategy, FareStrategy fareStrategy) {
        this.matchingStrategy = matchingStrategy;
        this.fareStrategy = fareStrategy;
    }

    public Ride requestRide(Rider rider, java.util.List<Driver> availableDrivers) throws NoDriverAvailableException {
        // Match Driver
        Optional<Driver> driverOpt = matchingStrategy.findDriver(rider, availableDrivers);
        
        if (driverOpt.isEmpty()) {
            throw new NoDriverAvailableException("No drivers available nearby!");
        }

        Driver driver = driverOpt.get();
        driver.setAvailable(false); // Update availability

        // Create Ride
        String rideId = "RIDE-" + (rides.size() + 1);
        Ride ride = new Ride(rideId, rider, driver);
        rides.put(rideId, ride);

        System.out.println("Ride assigned: " + rideId + " with Driver " + driver.getName());
        return ride;
    }

    public void completeRide(String rideId) {
        Ride ride = rides.get(rideId);
        if (ride != null && ride.getStatus() == RideStatus.ASSIGNED) {
            ride.setStatus(RideStatus.COMPLETED);
            ride.getDriver().setAvailable(true);
            ride.getDriver().incrementTrips();
            
            // Calculate Fare
            double fare = fareStrategy.calculateFare(ride);
            ride.setFare(fare);
            
            System.out.println("Ride " + rideId + " completed. Fare: $" + String.format("%.2f", fare));
        } else {
            System.out.println("Invalid Ride ID or Ride already completed.");
        }
    }
}