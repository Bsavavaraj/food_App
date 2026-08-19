package com.foodapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cart")
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(optional = false)
    private User user;

    public Cart() {}
    public Cart(Long id, User user) { this.id = id; this.user = user; }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private User user;
        public Builder id(Long id) { this.id = id; return this; }
        public Builder user(User user) { this.user = user; return this; }
        public Cart build() { return new Cart(id, user); }
    }
}
