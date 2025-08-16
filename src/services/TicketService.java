package services;

import Factory.SlotAllocationStrategyFactory;
import Strategy.SlotAllocationStrategy;
import controllers.TicketController;
import enums.SlotAllocationType;
import enums.VehicleType;
import models.*;
import repository.GateRepository;
import repository.ParkingLotRepository;
import repository.VehicleRepository;

import java.util.Date;
import java.util.Optional;

public class TicketService {
    GateRepository gateRepository;
    VehicleRepository vehicleRepository;
    ParkingLotRepository parkingLotRepository;


    public TicketService(GateRepository gateRepository, VehicleRepository vehicleRepository, ParkingLotRepository parkingLotRepository) {
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.parkingLotRepository = parkingLotRepository;
    }

    public Ticket createTicket(Long gateId, String reg_no, String owner_name, String owner_no, Long gate_no, VehicleType vehicle_type){

        //    1. we want to create ticket with all required data
            // - Get Gate - getGateById- in memory db

        Optional<Gate> gateOptional = gateRepository.getGateById(gateId);
        if (gateOptional.isEmpty()){
            throw new RuntimeException("Invalid Exception");
        }
        Gate gate = gateOptional.get();
        Ticket ticket = new Ticket();
        ticket.setNumber("12344"); // UUID - UUID Generator
        // - Add Entry time
        ticket.setEntry_time(new Date());
        ticket.setGate(gate);
        // Operator - we can get from gate
        ticket.setOperator(gate.getOperator());
        // Get Vehicle - findOrCreateVehicle - in memory db
        Vehicle vehicle = vehicleRepository.findOrCreateVehicle(reg_no, owner_name, owner_no, vehicle_type);

        ticket.setVehicle(vehicle);
        // 2. Allocate a slot to the ticket

        ParkingLot parkingLot = gate.getParkingLot();
        // call the slot Allocation Strategy with parking lot - get the strategy from factory

        Optional<ParkingSlot> parkingSlotOptional = SlotAllocationStrategyFactory.
                getStrategy(parkingLot.getSlot_allocation_type(), parkingLotRepository).
                allocateSlot(parkingLot, vehicle_type);
        if(parkingSlotOptional.isEmpty()){
            throw new RuntimeException("Parking lot is filled");
        }
        ticket.setParking_slot(parkingSlotOptional.get());
        return  ticket;
        //    3. save and return ticket
    }
}
