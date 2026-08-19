package com.foodapp.controller;

import com.foodapp.entity.OrderEntity;
import com.foodapp.entity.Restaurant;
import com.foodapp.entity.User;
import com.foodapp.repository.UserRepository;
import com.foodapp.service.FoodService;
import com.foodapp.service.OrderService;
import com.foodapp.service.RestaurantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserRepository userRepository;
    private final RestaurantService restaurantService;
    private final FoodService foodService;
    private final OrderService orderService;

    public AdminController(UserRepository userRepository, RestaurantService restaurantService,
                           FoodService foodService, OrderService orderService) {
        this.userRepository = userRepository;
        this.restaurantService = restaurantService;
        this.foodService = foodService;
        this.orderService = orderService;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> dashboard() {
        return ResponseEntity.ok(Map.of(
                "totalUsers", userRepository.count(),
                "totalRestaurants", restaurantService.findAll().size(),
                "totalFoods", foodService.findAll().size(),
                "totalOrders", orderService.findAll().size()
        ));
    }

    @GetMapping("/users")
    public List<User> allUsers() {
        return userRepository.findAll();
    }

    @PutMapping("/users/{id}/block")
    public ResponseEntity<Map<String, String>> blockUser(@PathVariable Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setBlocked(true);
        userRepository.save(user);
        return ResponseEntity.ok(Map.of("message", "User blocked"));
    }

    @PutMapping("/users/{id}/unblock")
    public ResponseEntity<Map<String, String>> unblockUser(@PathVariable Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setBlocked(false);
        userRepository.save(user);
        return ResponseEntity.ok(Map.of("message", "User unblocked"));
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/restaurants")
    public List<Restaurant> allRestaurants() {
        return restaurantService.findAll();
    }

    @DeleteMapping("/restaurants/{id}")
    public ResponseEntity<Void> deleteRestaurant(@PathVariable Long id) {
        restaurantService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/orders")
    public List<OrderEntity> allOrders() {
        return orderService.findAll();
    }
}
