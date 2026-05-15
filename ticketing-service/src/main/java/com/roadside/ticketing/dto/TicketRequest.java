package com.roadside.ticketing.dto;

import jakarta.validation.constraints.NotBlank;

public record TicketRequest(
        @NotBlank(message = "Ticket ID is required") String ticketId,
        @NotBlank(message = "Customer ID is required") String customerId,
        @NotBlank(message = "Issue type is required") String issueType,
        @NotBlank(message = "Status is required") String status
) {
}
