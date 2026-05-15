package com.roadside.billing.model;
public class Bill {
    private String billId, ticketId, status;
    private double amount;
    public Bill(String billId, String ticketId, double amount, String status) {
        this.billId = billId; this.ticketId = ticketId;
        this.amount = amount; this.status = status;
    }
    public String getBillId() { return billId; }
    public String getTicketId() { return ticketId; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
}
