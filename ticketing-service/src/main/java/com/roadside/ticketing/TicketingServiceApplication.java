package com.roadside.ticketing;

import com.roadside.ticketing.dto.TicketRequest;
import com.roadside.ticketing.dto.TicketResponse;
import com.roadside.ticketing.service.TicketService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

@SpringBootApplication
public class TicketingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TicketingServiceApplication.class, args);
    }

    @Bean
    public Function<TicketRequest, TicketResponse> createTicket(TicketService ticketService) {
        return ticketService::createTicket;
    }

    @Bean
    public Supplier<List<TicketResponse>> getAllTickets(TicketService ticketService) {
        return ticketService::getAllTickets;
    }
}
