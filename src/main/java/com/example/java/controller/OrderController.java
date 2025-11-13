package com.example.java.controller;

import com.example.java.entity.Order;
import com.example.java.entity.OrderItem;
import com.example.java.repository.OrderRepository;
import com.example.java.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:3000") // hoặc 5173 nếu bạn dùng React/Vite
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    // 🟢 1. Lấy tất cả đơn hàng
    @GetMapping
    public List<Order> getAllOrders() {
        List<Order> orders = orderRepository.findAllFull();

    orders.forEach(Order::calculateTotalAmount);

    return orders;
    }

    // 🟢 2. Lấy đơn hàng theo email
    @GetMapping("/email/{email}")
    public List<Order> getOrdersByEmail(@PathVariable String email) {
        return orderRepository.findByEmailOrderByOrderDateDesc(email);
    }

    // 🟢 3. Lấy đơn hàng theo trạng thái
    @GetMapping("/status/{status}")
    public List<Order> getOrdersByStatus(@PathVariable String status) {
        try {
            Order.OrderStatus orderStatus = Order.OrderStatus.valueOf(status.toUpperCase());
            return orderRepository.findByOrderStatus(orderStatus);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Trạng thái đơn hàng không hợp lệ: " + status);
        }
    }

    // 🟢 4. Lọc đơn hàng theo ngày
    @GetMapping("/date-range")
    public List<Order> getOrdersByDateRange(
            @RequestParam("start") String start,
            @RequestParam("end") String end) {
        LocalDateTime startDate = LocalDateTime.parse(start);
        LocalDateTime endDate = LocalDateTime.parse(end);
        return orderRepository.findByDateRange(startDate, endDate);
    }

    // 🟢 5. Lấy đơn hàng theo tổng tiền tối thiểu
    @GetMapping("/min-amount/{amount}")
    public List<Order> getOrdersByMinAmount(@PathVariable Double amount) {
        return orderRepository.findByMinAmount(amount);
    }

    // 🟢 6. Lấy chi tiết 1 đơn hàng theo ID
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        Optional<Order> order = orderRepository.findById(id);
        return order.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 🟢 7. Tạo đơn hàng mới
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
        order.setOrderDate(LocalDateTime.now());
        order.setOrderStatus(Order.OrderStatus.PENDING);
 orderRepository.save(order);
        Order savedOrder = orderRepository.save(order);

        // Lưu danh sách sản phẩm thuộc đơn hàng
        if (order.getOrderItems() != null) {
            for (OrderItem item : order.getOrderItems()) {
                item.setOrder(savedOrder);
                orderItemRepository.save(item);
            }
        }

        return ResponseEntity.ok(savedOrder);
    }

    // 🟡 8. Cập nhật trạng thái đơn hàng
    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        Optional<Order> optionalOrder = orderRepository.findById(id);
        if (optionalOrder.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Order order = optionalOrder.get();
        try {
            order.setOrderStatus(Order.OrderStatus.valueOf(status.toUpperCase()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(order);
        }

        orderRepository.save(order);
        return ResponseEntity.ok(order);
    }

    // 🔴 9. Xóa đơn hàng
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        if (!orderRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        orderRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // 🟣 10. Đếm tổng số đơn hàng (sửa endpoint cho đúng)
    @GetMapping("/count")
public ResponseEntity<?> getTotalOrders() {
    Long count = orderRepository.count();
    return ResponseEntity.ok(Map.of("count", count)); // đổi key thành "count"
}
}