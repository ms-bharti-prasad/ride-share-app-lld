package com.bharti.zetalld.models;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private List<Vehicle> vehicles;
    private int ridesOffered;
    private int ridesTaken;

    public User(String name) {
        this.name = name;
        this.vehicles = new ArrayList<>();
    }
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }
    public void incrementRidesOffered() {
        ridesOffered++;
    }
    public void incrementRidesTaken() {
        ridesTaken++;
    }

    public String getName() {
        return name;
    }
    public List<Vehicle> getVehicles() {
        return vehicles;
    }
    public int getRidesOffered() {
        return ridesOffered;
    }
    public int getRidesTaken() {
        return ridesTaken;
    }
}
