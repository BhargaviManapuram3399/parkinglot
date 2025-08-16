package models;

import enums.VehicleType;

public class Vehicle extends BaseClass{
    String reg_number;
    String owner_name;
    String owner_contact;
    VehicleType vehicle_Type;

    public Vehicle(String reg_number, String owner_name, String owner_contact, VehicleType vehicle_Type){
        this.reg_number = reg_number;
        this.owner_name = owner_name;
        this.owner_contact = owner_contact;
        this.vehicle_Type = vehicle_Type;
    }

    public String getReg_number() {
        return reg_number;
    }

    public void setReg_number(String reg_number) {
        this.reg_number = reg_number;
    }

    public String getOwner_name() {
        return owner_name;
    }

    public void setOwner_name(String owner_name) {
        this.owner_name = owner_name;
    }

    public String getOwner_contact() {
        return owner_contact;
    }

    public void setOwner_contact(String owner_contact) {
        this.owner_contact = owner_contact;
    }

    public VehicleType getVehicle_Type() {
        return vehicle_Type;
    }

    public void setVehicle_Type(VehicleType vehicle_Type) {
        this.vehicle_Type = vehicle_Type;
    }
}
