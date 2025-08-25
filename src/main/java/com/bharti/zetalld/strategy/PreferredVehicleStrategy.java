package com.bharti.zetalld.strategy;

import com.bharti.zetalld.models.Ride;

import java.util.List;

public class PreferredVehicleStrategy implements RideSelectionStrategy {
    @Override
    public Ride selectRide(List<Ride> rides, String preferredVehicle) {
        for(Ride ride : rides) {
            if(ride.isActive() && ride.getVehicle().getModel().equalsIgnoreCase(preferredVehicle)) {
                return ride;
            }
        }
        return null;
    }
}
