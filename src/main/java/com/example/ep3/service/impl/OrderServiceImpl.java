package com.example.ep3.service.impl;

import com.example.ep3.model.Order;
import com.example.ep3.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final List<Order> orders = new ArrayList<>();

    private Long currentId = 1L;

    @Override
    public List<Order> getAll() {
        return orders;
    }

    @Override
    public Order getById(Long id) {

        return orders.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }

    @Override
    public Order create(Order order) {

        order.setId(currentId++);

        orders.add(order);

        return order;
    }

    @Override
    public Order update(Long id, Order order) {

        Order existing = getById(id);

        existing.setCustomerName(
                order.getCustomerName());

        existing.setProduct(
                order.getProduct());

        existing.setQuantity(
                order.getQuantity());

        existing.setTotalAmount(
                order.getTotalAmount());

        return existing;
    }

    @Override
    public void delete(Long id) {

        orders.remove(getById(id));
    }
}