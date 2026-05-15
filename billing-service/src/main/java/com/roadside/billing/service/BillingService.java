package com.roadside.billing.service;

import com.roadside.billing.dto.BillRequest;
import com.roadside.billing.dto.BillResponse;
import com.roadside.billing.model.Bill;
import com.roadside.billing.repository.BillRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BillingService {

    private final BillRepository billRepository;

    public BillingService(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    @CircuitBreaker(name = "default")
    @Retry(name = "default")
    public BillResponse generateBill(BillRequest request) {
        var bill = new Bill(request.billId(), request.ticketId(), request.amount(), request.status());
        billRepository.save(bill);
        return mapToResponse(bill);
    }

    @CircuitBreaker(name = "default")
    @Retry(name = "default")
    public List<BillResponse> getPastBills() {
        return billRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @CircuitBreaker(name = "default")
    @Retry(name = "default")
    public Optional<BillResponse> getBillById(String billId) {
        return billRepository.findByBillId(billId)
                .map(this::mapToResponse);
    }

    @CircuitBreaker(name = "default")
    @Retry(name = "default")
    public List<BillResponse> getBillsByTicketId(String ticketId) {
        return billRepository.findByTicketId(ticketId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public String getStatusDescription(String status) {
        return switch (status) {
            case "PENDING" -> "Bill is awaiting payment";
            case "PAID" -> "Bill has been paid in full";
            case "OVERDUE" -> "Bill is past due date";
            case "CANCELLED" -> "Bill has been cancelled";
            default -> "Unknown bill status";
        };
    }

    private BillResponse mapToResponse(Bill bill) {
        return new BillResponse(
                bill.getBillId(),
                bill.getTicketId(),
                bill.getAmount(),
                bill.getStatus()
        );
    }
}
