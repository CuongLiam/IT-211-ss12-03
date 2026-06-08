package com.example.ep3.controller;

import com.example.ep3.exception.GlobalExceptionHandler;
import com.example.ep3.model.Order;
import com.example.ep3.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
@Import(GlobalExceptionHandler.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllOrders_Return200() throws Exception {

        List<Order> orders = List.of(
                new Order(
                        1L,
                        "John",
                        "Laptop",
                        1,
                        1000.0
                )
        );

        when(orderService.getAll())
                .thenReturn(orders);

        mockMvc.perform(
                        get("/api/orders")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].customerName").value("John"))
                .andExpect(jsonPath("$[0].product").value("Laptop"))
                .andExpect(jsonPath("$[0].quantity").value(1))
                .andExpect(jsonPath("$[0].totalAmount").value(1000.0));
    }

    @Test
    void getOrderById_Found_Return200() throws Exception {

        Order order = new Order(
                1L,
                "John",
                "Laptop",
                1,
                1000.0
        );

        when(orderService.getById(1L))
                .thenReturn(order);

        mockMvc.perform(
                        get("/api/orders/1")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.customerName").value("John"))
                .andExpect(jsonPath("$.product").value("Laptop"))
                .andExpect(jsonPath("$.quantity").value(1))
                .andExpect(jsonPath("$.totalAmount").value(1000.0));
    }

    @Test
    void getOrderById_NotFound_Return404() throws Exception {

        when(orderService.getById(99L))
                .thenThrow(new RuntimeException("Order not found"));

        mockMvc.perform(
                        get("/api/orders/99")
                )
                .andExpect(status().isNotFound());
    }

    @Test
    void createOrder_Return201() throws Exception {

        Order request = new Order(
                null,
                "John",
                "Laptop",
                1,
                1000.0
        );

        Order savedOrder = new Order(
                1L,
                "John",
                "Laptop",
                1,
                1000.0
        );

        when(orderService.create(any(Order.class)))
                .thenReturn(savedOrder);

        mockMvc.perform(
                        post("/api/orders")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.customerName").value("John"))
                .andExpect(jsonPath("$.product").value("Laptop"))
                .andExpect(jsonPath("$.quantity").value(1))
                .andExpect(jsonPath("$.totalAmount").value(1000.0));
    }
}