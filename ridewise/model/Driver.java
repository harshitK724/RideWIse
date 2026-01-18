package com.airtribe.ridewise.model;

public class Driver {
    private String id;
    private String name;
    private int x;
    private int y;
    private boolean available;
    private int tripsCompleted; // For LeastActiveDriverStrategy

    public Driver(String id, String name, int x, int y) {
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
        this.available = true;
        this.tripsCompleted = 0;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getX() { return x; }
    public int getY() { return y; }
    
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    
    public int getTripsCompleted() { return tripsCompleted; }
    public void incrementTrips() { this.tripsCompleted++; }
}