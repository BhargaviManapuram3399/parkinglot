package Factory;

import Strategy.RandomSlotAllocationStrategy;
import Strategy.SlotAllocationStrategy;
import enums.SlotAllocationType;
import repository.ParkingLotRepository;

public class SlotAllocationStrategyFactory {
    public static SlotAllocationStrategy getStrategy(SlotAllocationType type, ParkingLotRepository parkingLotRepository){
        if (type == SlotAllocationType.RANDOM){
            return new RandomSlotAllocationStrategy(parkingLotRepository);
        }
        throw new RuntimeException("Invalid Slot allocation type");

    };
}

