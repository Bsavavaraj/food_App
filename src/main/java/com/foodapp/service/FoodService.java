package com.foodapp.service;

import com.foodapp.entity.Food;
import com.foodapp.repository.FoodRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {

    private final FoodRepository foodRepository;

    public FoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    public List<Food> findAll() {
        return foodRepository.findAll();
    }

    public List<Food> findByRestaurant(Long restaurantId) {
        return foodRepository.findByRestaurantIdAndAvailableTrue(restaurantId);
    }

    public List<Food> findByRestaurantAndCategory(Long restaurantId, String category) {
        return foodRepository.findByRestaurantIdAndCategoryIgnoreCase(restaurantId, category);
    }

    public List<Food> search(String name) {
        return foodRepository.searchByName(name);
    }

    public List<Food> filterByCategory(String category) {
        return foodRepository.findByCategoryIgnoreCase(category);
    }

    public Food findById(Long id) {
        return foodRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Food not found"));
    }

    public Food save(Food food) {
        return foodRepository.save(food);
    }

    public void delete(Long id) {
        foodRepository.deleteById(id);
    }
}
