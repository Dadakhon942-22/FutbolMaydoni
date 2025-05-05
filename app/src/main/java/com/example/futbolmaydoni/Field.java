package com.example.futbolmaydoni;

public class Field {
    private String name;
    private String location;
    private String distance;

    public Field(String name, String location, String distance) {
        this.name = name;
        this.location = location;
        this.distance = distance;
    }

    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getDistance() { return distance; }

    @Override
    public String toString() {
        return name + " - " + distance;
    }
}

