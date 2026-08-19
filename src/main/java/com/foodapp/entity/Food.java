package com.foodapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "foods")
public class Food {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    @JoinColumn(name = "restaurant_id")
    private Restaurant restaurant;
    private String name;
    private String description;
    private Double price;
    private String category;
    private String image;
    private boolean available;

    public Food() {}
    public Food(Long id, Restaurant restaurant, String name, String description, Double price, String category, String image, boolean available) {
        this.id = id; this.restaurant = restaurant; this.name = name; this.description = description;
        this.price = price; this.category = category; this.image = image; this.available = available;
    }

    public Long getId() { return id; }
    public Restaurant getRestaurant() { return restaurant; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Double getPrice() { return price; }
    public String getCategory() { return category; }
    public String getImage() { return image; }
    public boolean isAvailable() { return available; }

    public void setId(Long id) { this.id = id; }
    public void setRestaurant(Restaurant restaurant) { this.restaurant = restaurant; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(Double price) { this.price = price; }
    public void setCategory(String category) { this.category = category; }
    public void setImage(String image) { this.image = image; }
    public void setAvailable(boolean available) { this.available = available; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private Restaurant restaurant; private String name; private String description;
        private Double price; private String category; private String image; private boolean available = true;
        public Builder id(Long id) { this.id = id; return this; }
        public Builder restaurant(Restaurant r) { this.restaurant = r; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder description(String d) { this.description = d; return this; }
        public Builder price(Double price) { this.price = price; return this; }
        public Builder category(String c) { this.category = c; return this; }
        public Builder image(String image) { this.image = image; return this; }
        public Builder available(boolean a) { this.available = a; return this; }
        public Food build() { return new Food(id, restaurant, name, description, price, category, image, available); }
    }
}
