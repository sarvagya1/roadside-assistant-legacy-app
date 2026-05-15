package com.roadside.billing.service;
import com.roadside.billing.dao.BillDao;
import com.roadside.billing.dao.impl.BillDaoImpl;
import com.roadside.billing.model.Bill;
import java.util.List;
public class BillingService {
    private BillDao dao = new BillDaoImpl();
    public void generateBill(Bill bill) { dao.save(bill); }
    public List<Bill> getPastBills() { return dao.findAll(); }
}
