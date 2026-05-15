package com.roadside.billing.controller;

import com.roadside.billing.dto.BillRequest;
import com.roadside.billing.dto.BillResponse;
import com.roadside.billing.service.BillingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bills")
@Tag(name = "Billing", description = "Billing management APIs")
public class BillingController {

    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    @PostMapping
    @Operation(summary = "Generate a new bill")
    public ResponseEntity<BillResponse> generateBill(@Valid @RequestBody BillRequest request) {
        var response = billingService.generateBill(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @Operation(summary = "Get all bills")
    public ResponseEntity<List<BillResponse>> getAllBills() {
        return ResponseEntity.ok(billingService.getPastBills());
    }

    @GetMapping("/{billId}")
    @Operation(summary = "Get bill by ID")
    public ResponseEntity<BillResponse> getBillById(@PathVariable String billId) {
        return billingService.getBillById(billId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/ticket/{ticketId}")
    @Operation(summary = "Get bills by ticket ID")
    public ResponseEntity<List<BillResponse>> getBillsByTicketId(@PathVariable String ticketId) {
        return ResponseEntity.ok(billingService.getBillsByTicketId(ticketId));
    }
}
