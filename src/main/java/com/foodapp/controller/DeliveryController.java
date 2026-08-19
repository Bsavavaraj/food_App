package com.foodapp.controller;

import com.foodapp.entity.OrderEntity;
import com.foodapp.entity.OrderStatus;
import com.foodapp.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/delivery")
public class DeliveryController {

    private final OrderService orderService;

    public DeliveryController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PutMapping("/{orderId}/status")
    public ResponseEntity<OrderEntity> updateStatus(
            @PathVariable Long orderId,
            @RequestParam String status) {
        OrderStatus orderStatus = OrderStatus.valueOf(status.toUpperCase());
        return ResponseEntity.ok(orderService.updateDeliveryStatus(orderId, orderStatus));
    }

    @GetMapping("/{orderId}/track")
    public ResponseEntity<Map<String, Object>> track(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderService.findById(orderId));
    }
}
