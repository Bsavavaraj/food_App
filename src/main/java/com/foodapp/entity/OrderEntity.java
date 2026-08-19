package com.foodapp.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne(optional = false)
    @JoinColumn(name = "restaurant_id")
    private Restaurant restaurant;
    private Double totalAmount;
    @Enumerated(EnumType.STRING)
    private OrderStatus status;
    private LocalDateTime orderDate;

    public OrderEntity() {}
    public OrderEntity(Long id, User user, Restaurant restaurant, Double totalAmount, OrderStatus status, LocalDateTime orderDate) {
        this.id = id; this.user = user; this.restaurant = restaurant;
        this.totalAmount = totalAmount; this.status = status; this.orderDate = orderDate;
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public Restaurant getRestaurant() { return restaurant; }
    public Double getTotalAmount() { return totalAmount; }
    public OrderStatus getStatus() { return status; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setRestaurant(Restaurant restaurant) { this.restaurant = restaurant; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private User user; private Restaurant restaurant;
        private Double totalAmount; private OrderStatus status; private LocalDateTime orderDate;
        public Builder id(Long id) { this.id = id; return this; }
        public Builder user(User user) { this.user = user; return this; }
        public Builder restaurant(Restaurant r) { this.restaurant = r; return this; }
        public Builder totalAmount(Double t) { this.totalAmount = t; return this; }
        public Builder status(OrderStatus s) { this.status = s; return this; }
        public Builder orderDate(LocalDateTime d) { this.orderDate = d; return this; }
        public OrderEntity build() { return new OrderEntity(id, user, restaurant, totalAmount, status, orderDate); }
    }
}
