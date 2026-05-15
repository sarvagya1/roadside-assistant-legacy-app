package com.roadside.ticketing.dto;

public record TicketResponse(
        String ticketId,
        String customerId,
        String issueType,
        String status
) {
}
