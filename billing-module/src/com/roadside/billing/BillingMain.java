package com.roadside.billing;
import com.roadside.billing.model.Bill;
import com.roadside.billing.service.BillingService;
public class BillingMain {
    public static void main(String[] args) {
        BillingService service = new BillingService();
        service.generateBill(new Bill("B001", "T001", 1500.0, "UNPAID"));
        System.out.println("Past Bills: " + service.getPastBills().size());
    }
}
