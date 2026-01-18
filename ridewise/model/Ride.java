package com.airtribe.ridewise.model;

public class Ride {
    private String id;
    private Rider rider;
    private Driver driver;
    private RideStatus status;
    private double fare;

    public Ride(String id, Rider rider, Driver driver) {
        this.id = id;
        this.rider = rider;
        this.driver = driver;
        this.status = RideStatus.ASSIGNED;
    }

    public String getId() { return id; }
    public Rider getRider() { return rider; }
    public Driver getDriver() { return driver; }
    public RideStatus getStatus() { return status; }
    public double getFare() { return fare; }

    public void setStatus(RideStatus status) { this.status = status; }
    public void setFare(double fare) { this.fare = fare; }
}