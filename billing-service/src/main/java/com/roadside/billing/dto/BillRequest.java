package com.roadside.billing.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record BillRequest(
        @NotBlank(message = "Bill ID is required") String billId,
        @NotBlank(message = "Ticket ID is required") String ticketId,
        @Positive(message = "Amount must be positive") double amount,
        @NotBlank(message = "Status is required") String status
) {
}
