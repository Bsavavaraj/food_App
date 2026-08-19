package com.foodapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    @JoinColumn(name = "order_id")
    private OrderEntity order;
    @ManyToOne(optional = false)
    @JoinColumn(name = "food_id")
    private Food food;
    private Integer quantity;
    private Double price;

    public OrderItem() {}
    public OrderItem(Long id, OrderEntity order, Food food, Integer quantity, Double price) {
        this.id = id; this.order = order; this.food = food; this.quantity = quantity; this.price = price;
    }

    public Long getId() { return id; }
    public OrderEntity getOrder() { return order; }
    public Food getFood() { return food; }
    public Integer getQuantity() { return quantity; }
    public Double getPrice() { return price; }
    public void setId(Long id) { this.id = id; }
    public void setOrder(OrderEntity order) { this.order = order; }
    public void setFood(Food food) { this.food = food; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public void setPrice(Double price) { this.price = price; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private OrderEntity order; private Food food; private Integer quantity; private Double price;
        public Builder id(Long id) { this.id = id; return this; }
        public Builder order(OrderEntity o) { this.order = o; return this; }
        public Builder food(Food food) { this.food = food; return this; }
        public Builder quantity(Integer q) { this.quantity = q; return this; }
        public Builder price(Double p) { this.price = p; return this; }
        public OrderItem build() { return new OrderItem(id, order, food, quantity, price); }
    }
}
