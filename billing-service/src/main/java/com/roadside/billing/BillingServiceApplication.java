package com.roadside.billing;

import com.roadside.billing.dto.BillRequest;
import com.roadside.billing.dto.BillResponse;
import com.roadside.billing.service.BillingService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

@SpringBootApplication
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }

    @Bean
    public Function<BillRequest, BillResponse> generateBill(BillingService billingService) {
        return billingService::generateBill;
    }

    @Bean
    public Supplier<List<BillResponse>> getPastBills(BillingService billingService) {
        return billingService::getPastBills;
    }
}
