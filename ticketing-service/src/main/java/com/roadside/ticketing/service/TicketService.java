package com.roadside.ticketing.service;

import com.roadside.ticketing.dto.TicketRequest;
import com.roadside.ticketing.dto.TicketResponse;
import com.roadside.ticketing.model.Ticket;
import com.roadside.ticketing.repository.TicketRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @CircuitBreaker(name = "default")
    @Retry(name = "default")
    public TicketResponse createTicket(TicketRequest request) {
        var ticket = new Ticket(request.ticketId(), request.customerId(), request.issueType(), request.status());
        ticketRepository.save(ticket);
        return mapToResponse(ticket);
    }

    @CircuitBreaker(name = "default")
    @Retry(name = "default")
    public List<TicketResponse> getAllTickets() {
        return ticketRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @CircuitBreaker(name = "default")
    @Retry(name = "default")
    public Optional<TicketResponse> getTicketById(String ticketId) {
        return ticketRepository.findByTicketId(ticketId)
                .map(this::mapToResponse);
    }

    @CircuitBreaker(name = "default")
    @Retry(name = "default")
    public List<TicketResponse> getTicketsByCustomerId(String customerId) {
        return ticketRepository.findByCustomerId(customerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public String getStatusDescription(String status) {
        return switch (status) {
            case "OPEN" -> "Ticket is open and awaiting assignment";
            case "IN_PROGRESS" -> "Ticket is being worked on";
            case "RESOLVED" -> "Ticket has been resolved";
            case "CLOSED" -> "Ticket is closed";
            default -> "Unknown ticket status";
        };
    }

    private TicketResponse mapToResponse(Ticket ticket) {
        return new TicketResponse(
                ticket.getTicketId(),
                ticket.getCustomerId(),
                ticket.getIssueType(),
                ticket.getStatus()
        );
    }
}
