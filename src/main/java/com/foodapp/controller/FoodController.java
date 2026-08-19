package com.foodapp.controller;

import com.foodapp.entity.Food;
import com.foodapp.service.FoodService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping
    public List<Food> all(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Long restaurantId) {
        if (search != null && !search.isBlank()) return foodService.search(search);
        if (restaurantId != null && category != null && !category.isBlank())
            return foodService.findByRestaurantAndCategory(restaurantId, category);
        if (category != null && !category.isBlank()) return foodService.filterByCategory(category);
        if (restaurantId != null) return foodService.findByRestaurant(restaurantId);
        return foodService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Food> byId(@PathVariable Long id) {
        return ResponseEntity.ok(foodService.findById(id));
    }

    @PostMapping
    public Food create(@RequestBody Food food) {
        return foodService.save(food);
    }

    @PutMapping("/{id}")
    public Food update(@PathVariable Long id, @RequestBody Food food) {
        Food current = foodService.findById(id);
        current.setName(food.getName());
        current.setDescription(food.getDescription());
        current.setPrice(food.getPrice());
        current.setCategory(food.getCategory());
        current.setImage(food.getImage());
        current.setAvailable(food.isAvailable());
        current.setRestaurant(food.getRestaurant());
        return foodService.save(current);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        foodService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
