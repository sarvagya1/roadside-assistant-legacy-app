package com.roadside.billing.dto;

public record BillResponse(
        String billId,
        String ticketId,
        double amount,
        String status
) {
}
