package com.roadside.billing.dao;
import com.roadside.billing.model.Bill;
import java.util.List;
public interface BillDao {
    void save(Bill bill);
    List<Bill> findAll();
}
