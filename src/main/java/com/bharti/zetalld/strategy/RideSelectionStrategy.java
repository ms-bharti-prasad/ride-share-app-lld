package com.bharti.zetalld.strategy;

import com.bharti.zetalld.models.Ride;

import java.util.List;

public interface RideSelectionStrategy {
    Ride selectRide(List<Ride> rides, String preferredVehicle);
}
