package com.bharti.zetalld.strategy;

import com.bharti.zetalld.models.Ride;

import java.util.List;

public class MostVacantStrategy implements RideSelectionStrategy {

    @Override
    public Ride selectRide(List<Ride> rides, String preferredVehicle) {
        Ride maxVacant = null;
        int maxSeats = -1;
        for (Ride ride : rides) {
            if(ride.isActive() && ride.getAvailableSeats() > maxSeats) {
                maxSeats = ride.getAvailableSeats();
                maxVacant = ride;
            }
        }
        return maxVacant;
    }
}
