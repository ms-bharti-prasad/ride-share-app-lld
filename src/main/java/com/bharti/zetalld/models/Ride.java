package com.bharti.zetalld.models;

import com.bharti.zetalld.enums.RideStatus;

import java.util.ArrayList;
import java.util.List;

public class Ride {

    private String id;
    private String origin;
    private String destination;
    private Vehicle vehicle;
    private int availableSeats;
    private User offeredBy;
    private List<User> takenBy;
    private RideStatus status;

    public Ride(String id, String origin, String destination, Vehicle vehicle, int availableSeats, User offeredBy) {
        this.id = id;
        this.origin = origin;
        this.destination = destination;
        this.vehicle = vehicle;
        this.availableSeats = availableSeats;
        this.offeredBy = offeredBy;
        this.takenBy = new ArrayList<>();
        this.status = RideStatus.ACTIVE;
    }

    public boolean isActive() {
        return status == RideStatus.ACTIVE;
    }

    public void takeRide(User user, int seats) {
        if(!isActive()) throw new RuntimeException("Ride is not active");
        if(availableSeats < seats) {
            throw new RuntimeException("Not enough seat available " );
        }
        availableSeats -= seats;
        takenBy.add(user);
        user.incrementRidesTaken();

    }

    public void endRide() {
        this.status = RideStatus.ENDED;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getOrigin() {
        return origin;
    }
    public void setOrigin(String origin) {
        this.origin = origin;

    }

    public String getDestination() {
        return destination;
    }
    public Vehicle getVehicle() {
        return vehicle;
    }
    public int getAvailableSeats() {
        return availableSeats;
    }
    public User getOfferedBy() {
        return offeredBy;
    }
    public RideStatus getStatus() {
        return status;
    }

}
