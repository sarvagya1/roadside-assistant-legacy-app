package com.roadside.ticketing.service;
import com.roadside.ticketing.dao.TicketDao;
import com.roadside.ticketing.dao.impl.TicketDaoImpl;
import com.roadside.ticketing.model.Ticket;
import java.util.List;
public class TicketService {
    private TicketDao dao = new TicketDaoImpl();
    public void createTicket(Ticket ticket) { dao.save(ticket); }
    public List<Ticket> getAllTickets() { return dao.findAll(); }
}
