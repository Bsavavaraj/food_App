package com.foodapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "restaurants")
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String address;
    private Double rating;
    private String image;
    private Double latitude;
    private Double longitude;

    public Restaurant() {}
    public Restaurant(Long id, String name, String address, Double rating, String image, Double latitude, Double longitude) {
        this.id = id; this.name = name; this.address = address; this.rating = rating;
        this.image = image; this.latitude = latitude; this.longitude = longitude;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public Double getRating() { return rating; }
    public String getImage() { return image; }
    public Double getLatitude() { return latitude; }
    public Double getLongitude() { return longitude; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setRating(Double rating) { this.rating = rating; }
    public void setImage(String image) { this.image = image; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private String name; private String address;
        private Double rating; private String image; private Double latitude; private Double longitude;
        public Builder id(Long id) { this.id = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder address(String address) { this.address = address; return this; }
        public Builder rating(Double rating) { this.rating = rating; return this; }
        public Builder image(String image) { this.image = image; return this; }
        public Builder latitude(Double lat) { this.latitude = lat; return this; }
        public Builder longitude(Double lng) { this.longitude = lng; return this; }
        public Restaurant build() { return new Restaurant(id, name, address, rating, image, latitude, longitude); }
    }
}
