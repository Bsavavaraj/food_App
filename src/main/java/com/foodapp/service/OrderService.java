package com.foodapp.service;

import com.foodapp.dto.OrderCreateRequest;
import com.foodapp.entity.*;
import com.foodapp.repository.OrderItemRepository;
import com.foodapp.repository.OrderRepository;
import com.foodapp.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final PaymentRepository paymentRepository;
    private final CartService cartService;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository,
                        PaymentRepository paymentRepository, CartService cartService) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.paymentRepository = paymentRepository;
        this.cartService = cartService;
    }

    @Transactional
    public Map<String, Object> placeOrder(User user, OrderCreateRequest request) {
        List<CartItem> cartItems = cartService.getItems(user);
        if (cartItems.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }

        Restaurant restaurant = cartItems.get(0).getFood().getRestaurant();
        double total = cartItems.stream()
                .mapToDouble(ci -> ci.getFood().getPrice() * ci.getQuantity())
                .sum();

        OrderEntity order = orderRepository.save(OrderEntity.builder()
                .user(user)
                .restaurant(restaurant)
                .totalAmount(total)
                .status(OrderStatus.ORDER_RECEIVED)
                .orderDate(LocalDateTime.now())
                .build());

        List<OrderItem> orderItems = cartItems.stream()
                .map(ci -> OrderItem.builder()
                        .order(order)
                        .food(ci.getFood())
                        .quantity(ci.getQuantity())
                        .price(ci.getFood().getPrice())
                        .build())
                .toList();
        orderItemRepository.saveAll(orderItems);

        PaymentMethod method = PaymentMethod.valueOf(request.paymentMethod().toUpperCase());
        PaymentStatus status = method == PaymentMethod.DUMMY ? PaymentStatus.SUCCESS : PaymentStatus.PENDING;
        paymentRepository.save(Payment.builder()
                .order(order)
                .paymentMethod(method)
                .paymentStatus(status)
                .build());

        cartService.clearCart(user);

        return Map.of("order", order, "items", orderItems);
    }

    public List<OrderEntity> findOrders(User user) {
        return orderRepository.findByUserId(user.getId());
    }

    public Map<String, Object> findById(Long id) {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        List<OrderItem> items = orderItemRepository.findByOrderId(id);
        return Map.of("order", order, "items", items);
    }

    public OrderEntity cancel(Long id) {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        if (order.getStatus() == OrderStatus.DELIVERED) {
            throw new IllegalArgumentException("Cannot cancel a delivered order");
        }
        order.setStatus(OrderStatus.CANCELLED);
        return orderRepository.save(order);
    }

    public OrderEntity updateDeliveryStatus(Long id, OrderStatus status) {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }

    public List<OrderEntity> findAll() {
        return orderRepository.findAll();
    }
}
