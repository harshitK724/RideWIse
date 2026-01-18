package com.airtribe.ridewise.model;

public class Rider {
    private String id;
    private String name;
    private int x; // X Coordinate
    private int y; // Y Coordinate

    public Rider(String id, String name, int x, int y) {
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getX() { return x; }
    public int getY() { return y; }
}