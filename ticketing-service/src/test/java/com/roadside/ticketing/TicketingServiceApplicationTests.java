package com.roadside.ticketing;

import com.roadside.ticketing.dto.TicketRequest;
import com.roadside.ticketing.dto.TicketResponse;
import com.roadside.ticketing.service.TicketService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TicketingServiceApplicationTests {

    @Autowired
    private TicketService ticketService;

    @Test
    void contextLoads() {
    }

    @Test
    void testCreateAndRetrieveTicket() {
        var request = new TicketRequest("T001", "C001", "Flat Tire", "OPEN");
        TicketResponse response = ticketService.createTicket(request);

        assertEquals("T001", response.ticketId());
        assertEquals("C001", response.customerId());
        assertEquals("Flat Tire", response.issueType());
        assertEquals("OPEN", response.status());

        List<TicketResponse> all = ticketService.getAllTickets();
        assertFalse(all.isEmpty());
    }

    @Test
    void testGetTicketById() {
        var request = new TicketRequest("T002", "C002", "Dead Battery", "OPEN");
        ticketService.createTicket(request);

        var result = ticketService.getTicketById("T002");
        assertTrue(result.isPresent());
        assertEquals("Dead Battery", result.get().issueType());
    }
}
