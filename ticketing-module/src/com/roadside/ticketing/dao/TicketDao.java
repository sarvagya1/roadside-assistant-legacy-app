package com.roadside.ticketing.dao;
import com.roadside.ticketing.model.Ticket;
import java.util.List;
public interface TicketDao {
    void save(Ticket ticket);
    List<Ticket> findAll();
}
