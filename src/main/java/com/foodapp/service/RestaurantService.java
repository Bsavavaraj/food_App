package com.foodapp.service;

import com.foodapp.entity.Restaurant;
import com.foodapp.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public List<Restaurant> findAll() { return restaurantRepository.findAll(); }

    public List<Restaurant> search(String name) { return new java.util.ArrayList<>(restaurantRepository.searchByName(name)); }

    public List<Restaurant> findByArea(String area) { return restaurantRepository.findByArea(area); }

    public List<Restaurant> findNearby(double userLat, double userLng) {
        return restaurantRepository.findAll().stream()
                .filter(r -> r.getLatitude() != null && r.getLongitude() != null)
                .filter(r -> haversine(userLat, userLng, r.getLatitude(), r.getLongitude()) <= 30.0)
                .sorted(Comparator.comparingDouble(r -> haversine(userLat, userLng, r.getLatitude(), r.getLongitude())))
                .toList();
    }

    // Haversine formula — returns distance in km
    private double haversine(double lat1, double lng1, double lat2, double lng2) {
        final int R = 6371;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLng = Math.toRadians(lng2 - lng1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLng / 2) * Math.sin(dLng / 2);
        return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }

    public Restaurant findById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));
    }

    public Restaurant save(Restaurant restaurant) { return restaurantRepository.save(restaurant); }

    public void delete(Long id) { restaurantRepository.deleteById(id); }
}
