package com.victorpaes.goodsdelivery.user;

public class Driver extends User{
    private String truckRegistration;
    private int truckCapacity;

    public Driver(int id, String firstName, String lastName, String email, String password,
                  String phone, String truckRegistration, int truckCapacity){
        super(id, firstName, lastName, email, password, phone);
        this.truckRegistration = truckRegistration;
        this.truckCapacity = truckCapacity;
    }

    public void setTruckRegistration(String truckRegistration) {
        this.truckRegistration = truckRegistration;
    }

    public void setTruckCapacity(int truckCapacity){
        this.truckCapacity = truckCapacity;
    }

    public String getTruckRegistration(){
        return truckRegistration;
    }

    public int getTruckCapacity(){
        return truckCapacity;
    }
}
