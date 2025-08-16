package repository;

import enums.VehicleType;
import models.Vehicle;

import java.util.Date;
import java.util.TreeMap;

public class VehicleRepository {
    TreeMap<String, Vehicle> vehicleStrore = new TreeMap<>();
    Long previousId = 0L;

    public Vehicle save(Vehicle vehicle){
        vehicle.setId(previousId);
        vehicle.setCreated_at(new Date());
        vehicle.setUpdated_at(new Date());
        vehicleStrore.put(vehicle.getReg_number(), vehicle);
        return vehicle;
    }
    public Vehicle findOrCreateVehicle(String reg_no, String ownerName, String ownerNo, VehicleType vehicleType){
        if(vehicleStrore.containsKey(reg_no)){
            return vehicleStrore.get(reg_no);
        }
        Vehicle vehicle = new Vehicle(reg_no, ownerName, ownerNo, vehicleType);
        return save(vehicle);
    }
}
