package com.foodapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne
    @JoinColumn(name = "restaurant_id")
    private Restaurant restaurant;
    @ManyToOne
    @JoinColumn(name = "food_id")
    private Food food;
    private Integer rating;
    private String comment;

    public Review() {}
    public Review(Long id, User user, Restaurant restaurant, Food food, Integer rating, String comment) {
        this.id = id; this.user = user; this.restaurant = restaurant;
        this.food = food; this.rating = rating; this.comment = comment;
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public Restaurant getRestaurant() { return restaurant; }
    public Food getFood() { return food; }
    public Integer getRating() { return rating; }
    public String getComment() { return comment; }
    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setRestaurant(Restaurant restaurant) { this.restaurant = restaurant; }
    public void setFood(Food food) { this.food = food; }
    public void setRating(Integer rating) { this.rating = rating; }
    public void setComment(String comment) { this.comment = comment; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private User user; private Restaurant restaurant; private Food food; private Integer rating; private String comment;
        public Builder id(Long id) { this.id = id; return this; }
        public Builder user(User user) { this.user = user; return this; }
        public Builder restaurant(Restaurant r) { this.restaurant = r; return this; }
        public Builder food(Food food) { this.food = food; return this; }
        public Builder rating(Integer rating) { this.rating = rating; return this; }
        public Builder comment(String comment) { this.comment = comment; return this; }
        public Review build() { return new Review(id, user, restaurant, food, rating, comment); }
    }
}
