package Strategy;

import enums.VehicleType;
import models.ParkingLot;
import models.ParkingSlot;

import java.util.Optional;

public interface SlotAllocationStrategy {
    public Optional<ParkingSlot> allocateSlot(ParkingLot parkingLot, VehicleType vehicleType);
}
