package com.example.ep3.service;

import com.example.ep3.model.Order;

import java.util.List;

public interface OrderService {

    List<Order> getAll();

    Order getById(Long id);

    Order create(Order order);

    Order update(Long id, Order order);

    void delete(Long id);
}