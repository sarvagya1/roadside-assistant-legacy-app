package com.roadside.billing.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bills")
public class Bill {

    @Id
    private String billId;
    private String ticketId;
    private double amount;
    private String status;

    protected Bill() {
    }

    public Bill(String billId, String ticketId, double amount, String status) {
        this.billId = billId;
        this.ticketId = ticketId;
        this.amount = amount;
        this.status = status;
    }

    public String getBillId() { return billId; }
    public void setBillId(String billId) { this.billId = billId; }
    public String getTicketId() { return ticketId; }
    public void setTicketId(String ticketId) { this.ticketId = ticketId; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
