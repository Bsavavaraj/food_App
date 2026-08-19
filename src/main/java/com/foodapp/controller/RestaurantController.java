package com.foodapp.controller;

import com.foodapp.entity.Restaurant;
import com.foodapp.service.RestaurantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @GetMapping
    public List<Restaurant> all(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String area,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) Double lat,
            @RequestParam(required = false) Double lng) {
        if (search != null && !search.isBlank()) {
            String q = search;
            List<Restaurant> results = restaurantService.search(q);
            // also search by area/city name
            List<Restaurant> byArea = restaurantService.findByArea(q);
            byArea.forEach(r -> { if (!results.contains(r)) results.add(r); });
            return results;
        }
        if (city != null && !city.isBlank()) return restaurantService.findByArea(city);
        if (area != null && !area.isBlank()) return restaurantService.findByArea(area);
        if (lat != null && lng != null) return restaurantService.findNearby(lat, lng);
        return restaurantService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> byId(@PathVariable Long id) {
        return ResponseEntity.ok(restaurantService.findById(id));
    }

    @PostMapping
    public Restaurant create(@RequestBody Restaurant restaurant) {
        return restaurantService.save(restaurant);
    }

    @PutMapping("/{id}")
    public Restaurant update(@PathVariable Long id, @RequestBody Restaurant restaurant) {
        Restaurant current = restaurantService.findById(id);
        current.setName(restaurant.getName());
        current.setAddress(restaurant.getAddress());
        current.setRating(restaurant.getRating());
        current.setImage(restaurant.getImage());
        return restaurantService.save(current);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        restaurantService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
