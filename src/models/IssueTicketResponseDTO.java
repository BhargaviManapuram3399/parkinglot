package models;

import enums.ResponseStatus;

import java.util.Date;

public class IssueTicketResponseDTO {
    String ticket_number;
    Date entry_time;
    String slot_number;
    String response_msg;
    ResponseStatus status;

    public IssueTicketResponseDTO(String ticket_number, Date entry_time, String slot_number){
        this.ticket_number = ticket_number;
        this.entry_time = entry_time;
        this.slot_number = slot_number;
    }
    public IssueTicketResponseDTO(){}

    public String getTicket_number() {
        return ticket_number;
    }

    public void setTicket_number(String ticket_number) {
        this.ticket_number = ticket_number;
    }

    public Date getEntry_time() {
        return entry_time;
    }

    public void setEntry_time(Date entry_time) {
        this.entry_time = entry_time;
    }

    public String getSlot_number() {
        return slot_number;
    }

    public void setSlot_number(String slot_number) {
        this.slot_number = slot_number;
    }

    public String getResponse_msg() {
        return response_msg;
    }

    public void setResponse_msg(String response_msg) {
        this.response_msg = response_msg;
    }

    public ResponseStatus getStatus() {
        return status;
    }

    public void setStatus(ResponseStatus status) {
        this.status = status;
    }
}
