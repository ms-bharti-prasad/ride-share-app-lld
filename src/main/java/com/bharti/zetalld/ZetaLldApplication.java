package com.bharti.zetalld;

import com.bharti.zetalld.enums.RideSelectionStrategyType;
import com.bharti.zetalld.enums.VehicleType;
import com.bharti.zetalld.models.User;
import com.bharti.zetalld.models.Vehicle;
import com.bharti.zetalld.services.RideManager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ZetaLldApplication {

    public static void main(String[] args) {
        RideManager manager = RideManager.getInstance();

        User u1 = new User("Rohan");
        User u2 = new User("Shashank");
        User u3 = new User("Nandini");

        Vehicle v1 = new Vehicle("Swift", "KA-01-12345", VehicleType.CAR, u1);
        Vehicle v2 = new Vehicle("Baleno", "KA-02-12345", VehicleType.CAR, u2);

        u1.addVehicle(v1);
        u2.addVehicle(v2);

        manager.addUser(u1);
        manager.addUser(u2);
        manager.addUser(u3);

        manager.offerRide("R1", "Hyderabad", "Bangalore", v1, 1);
        manager.offerRide("R2", "Hyderabad", "Bangalore", v2, 1);

        manager.selectRide("Nandini", 2, RideSelectionStrategyType.MOST_VACANT, "Swift");

        manager.selectRide("Nandini", 2, RideSelectionStrategyType.MOST_VACANT, "Swift");
        manager.endRide("R2");

        manager.printStatus();
    }

}
