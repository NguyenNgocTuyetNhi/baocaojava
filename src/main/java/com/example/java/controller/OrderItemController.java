package com.example.java.controller;

import com.example.java.entity.OrderItem;
import com.example.java.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/order-items")
@CrossOrigin(origins = "http://localhost:3000") // hoặc 5173 nếu bạn dùng React/Vite
public class OrderItemController {

    @Autowired
    private OrderItemRepository orderItemRepository;

    // 🟢 Lấy toàn bộ order items
    @GetMapping
    public List<OrderItem> getAllOrderItems() {
        return orderItemRepository.findAll();
    }
    
    // 🟢 Lấy order items theo order ID
    @GetMapping("/order/{orderId}")
    public List<OrderItem> getOrderItemsByOrderId(@PathVariable Long orderId) {
        return orderItemRepository.findByOrder_OrderId(orderId);
    }
}
