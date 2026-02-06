package com.example.OrderService.controller;

import com.example.OrderService.response.OrderResponse;
import com.example.OrderService.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @Autowired
    private OrderService OrderService;

    @GetMapping("/orders/{id}")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable("id") int id) {
        OrderResponse order = OrderService.getOrderById(id);
        return ResponseEntity.status(HttpStatus.OK).body(order);
    }
}