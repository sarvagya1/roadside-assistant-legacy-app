package com.roadside.ticketing.dao.impl;
import com.roadside.ticketing.dao.TicketDao;
import com.roadside.ticketing.model.Ticket;
import java.util.*;
public class TicketDaoImpl implements TicketDao {
    private static final List<Ticket> STORE = new ArrayList<Ticket>();
    public void save(Ticket ticket) { STORE.add(ticket); }
    public List<Ticket> findAll() { return new ArrayList<Ticket>(STORE); }
}
