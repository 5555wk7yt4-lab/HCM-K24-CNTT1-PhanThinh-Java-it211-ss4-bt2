package com.example.it211ss4b2.controller;

import com.example.it211ss4b2.model.Order;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        // Tự sinh orderId bằng UUID
        String orderId = UUID.randomUUID().toString();
        order.setOrderId(orderId);
        
        // Trong thực tế, đây là nơi lưu vào database
        // Ở đây chúng ta trả về đối tượng Order đã có ID
        return order;
    }
}
