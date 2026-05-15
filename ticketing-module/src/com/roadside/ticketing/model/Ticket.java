package com.roadside.ticketing.model;
public class Ticket {
    private String ticketId, customerId, issueType, status;
    public Ticket(String ticketId, String customerId, String issueType, String status) {
        this.ticketId = ticketId; this.customerId = customerId;
        this.issueType = issueType; this.status = status;
    }
    public String getTicketId() { return ticketId; }
    public String getCustomerId() { return customerId; }
    public String getIssueType() { return issueType; }
    public String getStatus() { return status; }
}
