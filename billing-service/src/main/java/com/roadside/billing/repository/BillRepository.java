package com.roadside.billing.repository;

import com.roadside.billing.model.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BillRepository extends JpaRepository<Bill, String> {

    Optional<Bill> findByBillId(String billId);

    List<Bill> findByTicketId(String ticketId);
}
