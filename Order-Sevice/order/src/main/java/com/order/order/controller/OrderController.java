package com.order.order.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.order.order.model.Order;
import com.order.order.repository.OrderRepository;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderRepository or;

    @GetMapping
    public List<Order> all() {
        return or.findAll();
    }

    @PostMapping
    public Order create(@RequestBody Order order) {
        return or.save(order);
    }
}
