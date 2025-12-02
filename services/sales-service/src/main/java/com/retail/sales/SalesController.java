package com.retail.sales;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sales")
public class SalesController {

    private final SalesOrderService service;

    public SalesController(SalesOrderService service) {
        this.service = service;
    }

    @GetMapping("/ping")
    public String ping() {
        return "Sales Service is alive!";
    }

    @PostMapping("/orders")
    public SalesOrder createOrder(@RequestBody SalesOrder order) {
        return service.createOrder(order);
    }

    @GetMapping("/orders/{id}")
    public SalesOrder getOrder(@PathVariable Long id) {
        return service.getOrder(id);
    }

    @GetMapping("/orders")
    public List<SalesOrder> getAllOrders() {
        return service.getAllOrders();
    }
}
