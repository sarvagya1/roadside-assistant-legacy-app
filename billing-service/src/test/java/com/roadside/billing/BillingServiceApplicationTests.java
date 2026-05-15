package com.roadside.billing;

import com.roadside.billing.dto.BillRequest;
import com.roadside.billing.dto.BillResponse;
import com.roadside.billing.service.BillingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BillingServiceApplicationTests {

    @Autowired
    private BillingService billingService;

    @Test
    void contextLoads() {
    }

    @Test
    void testGenerateAndRetrieveBill() {
        var request = new BillRequest("B001", "T001", 1500.0, "UNPAID");
        BillResponse response = billingService.generateBill(request);

        assertEquals("B001", response.billId());
        assertEquals("T001", response.ticketId());
        assertEquals(1500.0, response.amount());
        assertEquals("UNPAID", response.status());

        List<BillResponse> all = billingService.getPastBills();
        assertFalse(all.isEmpty());
    }

    @Test
    void testGetBillById() {
        var request = new BillRequest("B002", "T002", 2000.0, "UNPAID");
        billingService.generateBill(request);

        var result = billingService.getBillById("B002");
        assertTrue(result.isPresent());
        assertEquals(2000.0, result.get().amount());
    }
}
