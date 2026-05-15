package com.roadside.billing.dao.impl;
import com.roadside.billing.dao.BillDao;
import com.roadside.billing.model.Bill;
import java.util.*;
public class BillDaoImpl implements BillDao {
    private static final List<Bill> STORE = new ArrayList<Bill>();
    public void save(Bill bill) { STORE.add(bill); }
    public List<Bill> findAll() { return new ArrayList<Bill>(STORE); }
}
