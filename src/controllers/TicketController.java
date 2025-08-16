package controllers;

import enums.ResponseStatus;
import enums.VehicleType;
import models.*;
import services.TicketService;


// singletons for controller, service, repository --> springboot

public class TicketController {
    private TicketService ticketService;
    private IssueTicketResponseDTO responseDTO;

    public TicketController(TicketService ticketService){
        this.ticketService = ticketService;
    }

    public IssueTicketResponseDTO createTicket(IssueTicketRequestDTO requestDTO){

        try{
            Ticket ticket = ticketService.createTicket(requestDTO.getGate_id(), requestDTO.getReg_number(), requestDTO.getOwner_name(),
                    requestDTO.getOwner_number(),requestDTO.getGate_id(),requestDTO.getVehicle_type());
            responseDTO = new IssueTicketResponseDTO(ticket.getNumber(),
                    ticket.getEntry_time(), ticket.getParking_slot().getNumber());

            responseDTO.setResponse_msg("Ticket Created Successfully");
            responseDTO.setStatus(ResponseStatus.SUCCESS);
        }catch (Exception e){
            System.out.println("Error occured in create ticket :" + e.getMessage());
            responseDTO = new IssueTicketResponseDTO();
            responseDTO.setResponse_msg("Ticket creation failed");
            responseDTO.setStatus(ResponseStatus.FAILURE);
        }
        return responseDTO;

    }
}
