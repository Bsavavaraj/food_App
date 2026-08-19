package com.foodapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cart_items")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    @JoinColumn(name = "cart_id")
    private Cart cart;
    @ManyToOne(optional = false)
    @JoinColumn(name = "food_id")
    private Food food;
    private Integer quantity;

    public CartItem() {}
    public CartItem(Long id, Cart cart, Food food, Integer quantity) {
        this.id = id; this.cart = cart; this.food = food; this.quantity = quantity;
    }

    public Long getId() { return id; }
    public Cart getCart() { return cart; }
    public Food getFood() { return food; }
    public Integer getQuantity() { return quantity; }
    public void setId(Long id) { this.id = id; }
    public void setCart(Cart cart) { this.cart = cart; }
    public void setFood(Food food) { this.food = food; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private Cart cart; private Food food; private Integer quantity;
        public Builder id(Long id) { this.id = id; return this; }
        public Builder cart(Cart cart) { this.cart = cart; return this; }
        public Builder food(Food food) { this.food = food; return this; }
        public Builder quantity(Integer quantity) { this.quantity = quantity; return this; }
        public CartItem build() { return new CartItem(id, cart, food, quantity); }
    }
}
