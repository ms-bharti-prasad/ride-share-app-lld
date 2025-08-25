package com.bharti.zetalld.models;

import com.bharti.zetalld.enums.VehicleType;

public class Vehicle {
    private String model;
    private String registrationNumber;
    private VehicleType type;
    private  User  owner;

    public Vehicle(String model, String registrationNumber, VehicleType type, User owner) {
        this.model = model;
        this.registrationNumber = registrationNumber;
        this.type = type;
        this.owner = owner;
    }

    public String getModel() {
        return model;
    }
    public void setModel(String name) {
        this.model = model;
    }
    public String getRegistrationNumber() {
        return registrationNumber;
    }
    public VehicleType getType() {
        return type;
    }

    public User getOwner() {
        return owner;
    }
}
