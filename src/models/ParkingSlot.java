package models;

import enums.ParkingSlotStatus;

import java.util.List;

public class ParkingSlot extends BaseClass{
    String number;
    ParkingSlotStatus status;
    List<AllowedVehicle> allowed_vehicles;
    ParkingFloor floor;

    public ParkingSlot(String number, ParkingSlotStatus status, List<AllowedVehicle> allowed_vehicles, ParkingFloor floor) {
        this.number = number;
        this.status = status;
        this.allowed_vehicles = allowed_vehicles;
        this.floor = floor;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public ParkingSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ParkingSlotStatus status) {
        this.status = status;
    }

    public List<AllowedVehicle> getAllowed_vehicles() {
        return allowed_vehicles;
    }

    public void setAllowed_vehicles(List<AllowedVehicle> allowed_vehicles) {
        this.allowed_vehicles = allowed_vehicles;
    }

    public ParkingFloor getFloor() {
        return floor;
    }

    public void setFloor(ParkingFloor floor) {
        this.floor = floor;
    }
}
