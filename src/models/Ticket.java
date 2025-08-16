package models;

import java.util.Date;

public class Ticket {
    String number;
    Date entry_time;
    Gate gate;
    Vehicle vehicle;
    Operator operator;
    ParkingSlot parking_slot;

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Date getEntry_time() {
        return entry_time;
    }

    public void setEntry_time(Date entry_time) {
        this.entry_time = entry_time;
    }

    public Gate getGate() {
        return gate;
    }

    public void setGate(Gate gate) {
        this.gate = gate;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Operator getOperator() {
        return operator;
    }

    public void setOperator(Operator operator) {
        this.operator = operator;
    }

    public ParkingSlot getParking_slot() {
        return parking_slot;
    }

    public void setParking_slot(ParkingSlot parking_slot) {
        this.parking_slot = parking_slot;
    }
}
