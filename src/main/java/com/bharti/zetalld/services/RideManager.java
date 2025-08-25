package com.bharti.zetalld.services;

import com.bharti.zetalld.enums.RideSelectionStrategyType;
import com.bharti.zetalld.models.Ride;
import com.bharti.zetalld.models.User;
import com.bharti.zetalld.models.Vehicle;
import com.bharti.zetalld.strategy.MostVacantStrategy;
import com.bharti.zetalld.strategy.PreferredVehicleStrategy;
import com.bharti.zetalld.strategy.RideSelectionStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.bharti.zetalld.enums.RideSelectionStrategyType.MOST_VACANT;
import static com.bharti.zetalld.enums.RideSelectionStrategyType.PREFERRED_VEHICLE;

public class RideManager {
    private static RideManager instance;
    private Map<String, User> users;
    private Map<String, Ride> rides;

    private RideManager() {
        users = new HashMap<>();
        rides = new HashMap<>();
    }

    public static RideManager getInstance() {
        if (instance == null) {
            instance = new RideManager();
        }
        return instance;
    }

    public void addUser(User user) {
        if(users.containsKey(user.getName())) throw new RuntimeException("User already exists");
        users.put(user.getName(), user);
    }

    public void offerRide(String rideId, String origin, String destination, Vehicle vehicle, int seats) {
        if(rides.containsKey(rideId)) throw new RuntimeException("Ride already exists");
        Ride ride = new Ride(rideId, origin, destination, vehicle, seats, vehicle.getOwner());
        rides.put(rideId, ride);
        vehicle.getOwner().incrementRidesOffered();
    }

    public void selectRide(String userName, int seats, RideSelectionStrategyType strategyType, String preferredVehicles){
        User user = users.get(userName);
        if(user == null) throw new RuntimeException("User not found");
        List<Ride> activeRides = new ArrayList<>();
        for(Ride ride: rides.values()){
            if(ride.isActive() && ride.getOrigin().equalsIgnoreCase("Hyderabad") && ride.getDestination().equalsIgnoreCase("Bangalore")){
                activeRides.add(ride);
            }
        }

        RideSelectionStrategy strategy = RideSelectionStrategyManager.getStrategy(strategyType);
        Ride selectedRide = strategy.selectRide(activeRides, preferredVehicles);

        if(selectedRide == null) {
            System.out.println("No ride available for " + userName);
        }else{
            selectedRide.takeRide(user, seats);

        }
    }

    public void endRide(String rideId){
        if(!rides.containsKey(rideId)) throw new RuntimeException("Ride not found");
        rides.get(rideId).endRide();
    }

    public void printStatus(){
        for(User user: users.values()){
            System.out.println(user.getName() + ": Offered=" +  user.getRidesOffered());
            System.out.println(user.getName() + ": Taken=" +  user.getRidesTaken());
        }
    }

}
