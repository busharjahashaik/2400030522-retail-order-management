package com.example.retailorder.controller;

import com.example.retailorder.model.Order;
import com.example.retailorder.dto.OrderRequestDto;
import com.example.retailorder.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // GET ALL ORDERS
    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    // SAFE GET BY ID
    @GetMapping("/id/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    // CREATE ORDER
    @PostMapping
    public Order createOrder(@RequestBody OrderRequestDto request) {
        return orderService.createOrder(request);
    }

    // SAFE CANCEL ORDER
    @PutMapping("/id/{id}/cancel")
    public void cancelOrder(@PathVariable Long id) {
        orderService.cancelOrder(id);
    }
}