package com.roadside.customer.dto;

import jakarta.validation.constraints.NotBlank;

public record CustomerRequest(
        @NotBlank(message = "Customer ID is required") String customerId,
        @NotBlank(message = "Name is required") String name,
        @NotBlank(message = "Phone is required") String phone
) {
}
