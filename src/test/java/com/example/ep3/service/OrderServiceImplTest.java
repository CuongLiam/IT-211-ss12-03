package com.example.ep3.service;

import com.example.ep3.model.Order;
import com.example.ep3.service.impl.OrderServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    private OrderServiceImpl orderService;

    @BeforeEach
    void setup() {

        orderService = new OrderServiceImpl();

        orderService.create(
                new Order(
                        null,
                        "John",
                        "Laptop",
                        1,
                        1000.0
                )
        );
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {

        List<Order> result =
                orderService.getAll();

        assertFalse(result.isEmpty());
    }

    @Test
    void getOrderById_Found() {

        Order order =
                orderService.getById(1L);

        assertEquals(
                "John",
                order.getCustomerName()
        );
    }

    @Test
    void getOrderById_NotFound_ThrowException() {

        assertThrows(
                RuntimeException.class,
                () -> orderService.getById(999L)
        );
    }

    @Test
    void addOrder_Success() {

        Order order =
                new Order(
                        null,
                        "Mike",
                        "Phone",
                        2,
                        500.0
                );

        Order saved =
                orderService.create(order);

        assertNotNull(saved.getId());

        assertEquals(
                "Mike",
                saved.getCustomerName()
        );
    }

    @Test
    void updateOrder_Success() {

        Order update =
                new Order(
                        null,
                        "David",
                        "Tablet",
                        3,
                        800.0
                );

        Order result =
                orderService.update(
                        1L,
                        update
                );

        assertEquals(
                "David",
                result.getCustomerName()
        );
    }

    @Test
    void deleteOrder_RemovesElement() {

        int before =
                orderService.getAll().size();

        orderService.delete(1L);

        int after =
                orderService.getAll().size();

        assertEquals(
                before - 1,
                after
        );
    }


}