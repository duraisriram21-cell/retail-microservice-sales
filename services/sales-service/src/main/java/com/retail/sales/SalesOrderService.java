package com.retail.sales;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SalesOrderService {

    private final SalesOrderRepository repository;

    public SalesOrderService(SalesOrderRepository repository) {
        this.repository = repository;
    }

    public SalesOrder createOrder(SalesOrder order) {
        return repository.save(order);
    }

    public SalesOrder getOrder(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<SalesOrder> getAllOrders() {
        return repository.findAll();
    }
}
