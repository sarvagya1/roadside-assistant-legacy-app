package com.roadside.ticketing;
import com.roadside.ticketing.model.Ticket;
import com.roadside.ticketing.service.TicketService;
public class TicketingMain {
    public static void main(String[] args) {
        TicketService service = new TicketService();
        service.createTicket(new Ticket("T001", "C001", "Flat Tire", "OPEN"));
        System.out.println("Created Tickets: " + service.getAllTickets().size());
    }
}
