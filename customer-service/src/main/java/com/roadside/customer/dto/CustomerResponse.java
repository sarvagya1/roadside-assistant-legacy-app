package com.roadside.customer.dto;

public record CustomerResponse(
        String customerId,
        String name,
        String phone
) {
}
