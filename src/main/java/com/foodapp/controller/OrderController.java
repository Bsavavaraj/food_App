package com.foodapp.controller;

import com.foodapp.dto.OrderCreateRequest;
import com.foodapp.entity.OrderEntity;
import com.foodapp.entity.User;
import com.foodapp.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> placeOrder(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody OrderCreateRequest request) {
        return ResponseEntity.ok(orderService.placeOrder(user, request));
    }

    @GetMapping
    public List<OrderEntity> orders(@AuthenticationPrincipal User user) {
        return orderService.findOrders(user);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> byId(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.findById(id));
    }

    @PutMapping("/cancel/{id}")
    public OrderEntity cancel(@PathVariable Long id) {
        return orderService.cancel(id);
    }
}
