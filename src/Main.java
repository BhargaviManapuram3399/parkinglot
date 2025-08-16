import controllers.TicketController;
import enums.*;
import models.*;
import repository.GateRepository;
import repository.ParkingLotRepository;
import repository.VehicleRepository;
import services.TicketService;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // create Controller
        // create Service
        // create Repository

        GateRepository gateRepository = new GateRepository();
        VehicleRepository vehicleRepository = new VehicleRepository();
        ParkingLotRepository parkingLotRepository = new ParkingLotRepository();

        TicketService ticketService = new TicketService(gateRepository,vehicleRepository,parkingLotRepository);

        TicketController controller = new TicketController(ticketService);

        Operator operator = new Operator("Raju", "PL0123");

        Gate gateEntry1 = new Gate(GateType.ENTRY, 12, operator, GateStatus.OPEN);
        Gate gateEntry2 = new Gate(GateType.ENTRY, 13, operator, GateStatus.OPEN);
        Gate gateExit1 = new Gate(GateType.EXIT, 14, operator, GateStatus.OPEN);
        Gate gateExit2 = new Gate(GateType.EXIT, 15, operator, GateStatus.OPEN);

        ParkingLot parkingLot = new ParkingLot("Nexus Parking Lot");

        List<Gate> entryGates = new ArrayList<>();
        entryGates.add(gateEntry1);
        entryGates.add(gateEntry2);

        parkingLot.setEntry_gates(entryGates);
        parkingLot.setStatus(ParkingLotStatus.EMPTY);

        List<Gate> exitGates = new ArrayList<>();
        exitGates.add(gateExit1);
        exitGates.add(gateExit2);

        parkingLot.setExit_gates(exitGates);
        parkingLot.setSlot_allocation_type(SlotAllocationType.RANDOM);
        parkingLot.setId(12345667L);

        ParkingFloor parkingFloor = new ParkingFloor();
        parkingFloor.setFloor_number(1);
        parkingFloor.setStatus(FloorStatus.OPEN);

        List<ParkingFloor> parkingFloors = new ArrayList<>();
        parkingFloors.add(parkingFloor);


        List<ParkingSlot> parkingSlots = new ArrayList<>();

        List<AllowedVehicle> av1List = new ArrayList<>();
        av1List.add(new AllowedVehicle(VehicleType.BIKE, 10));

        List<AllowedVehicle> av2List = new ArrayList<>();
        av1List.add(new AllowedVehicle(VehicleType.CAR, 1));

        List<AllowedVehicle> av3List = new ArrayList<>();
        av1List.add(new AllowedVehicle(VehicleType.TRUCK, 1));

        List<AllowedVehicle> av4List = new ArrayList<>();
        av1List.add(new AllowedVehicle(VehicleType.BIKE, 3));



        parkingSlots.add(new ParkingSlot("1", ParkingSlotStatus.EMPTY, av1List, parkingFloor));
        parkingSlots.add(new ParkingSlot("2", ParkingSlotStatus.EMPTY, av2List, parkingFloor));
        parkingSlots.add(new ParkingSlot("3", ParkingSlotStatus.EMPTY, av3List, parkingFloor));
        parkingSlots.add(new ParkingSlot("4", ParkingSlotStatus.EMPTY, av4List, parkingFloor));
        parkingFloor.setSlots(parkingSlots);

        parkingLot.setFloors(parkingFloors);
        gateEntry1.setParkingLot(parkingLot);
        gateEntry2.setParkingLot(parkingLot);
        gateExit1.setParkingLot(parkingLot);
        gateExit2.setParkingLot(parkingLot);

        gateRepository.saveGate(gateEntry1);
        gateRepository.saveGate(gateEntry2);
        gateRepository.saveGate(gateExit1);
        gateRepository.saveGate(gateExit2);

        parkingLotRepository.save(parkingLot);

        IssueTicketRequestDTO requestDTO = new IssueTicketRequestDTO();
        requestDTO.setReg_number("AP39CT9513");
        requestDTO.setGate_id(1L);
        requestDTO.setOwner_name("Bhargavi");
        requestDTO.setVehicle_type(VehicleType.CAR);
        requestDTO.setOwner_number("9701397993");

        IssueTicketResponseDTO responseDTO = controller.createTicket(requestDTO);
        if(responseDTO.getStatus().equals(ResponseStatus.SUCCESS)){
            System.out.println(responseDTO.getResponse_msg());
            System.out.println("Ticket " + responseDTO.getTicket_number() + " at slot : " + responseDTO.getSlot_number());
        }
        else{
            System.out.println(responseDTO.getResponse_msg());
        }

        IssueTicketRequestDTO requestDTO2 = new IssueTicketRequestDTO();
        requestDTO2.setReg_number("AP39CT9513");
        requestDTO2.setGate_id(1L);
        requestDTO2.setOwner_name("Bhargavi");
        requestDTO2.setVehicle_type(VehicleType.CAR);
        requestDTO2.setOwner_number("9701397993");

        responseDTO = controller.createTicket(requestDTO2);
        if(responseDTO.getStatus().equals(ResponseStatus.SUCCESS)){
            System.out.println(responseDTO.getResponse_msg());
            System.out.println("Ticket " + responseDTO.getTicket_number() + " at slot : " + responseDTO.getSlot_number());
        }
        else{
            System.out.println(responseDTO.getResponse_msg());
        }


    }
    }