package com.example.ep3.controller;

import com.example.ep3.model.Order;
import com.example.ep3.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<List<Order>> getAll() {
        return ResponseEntity.ok(
                orderService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                orderService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Order> create(
            @RequestBody Order order) {

        return ResponseEntity.status(
                        HttpStatus.CREATED)
                .body(orderService.create(order));
    }
}