package com.foodapp.repository;

import com.foodapp.entity.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FoodRepository extends JpaRepository<Food, Long> {
    List<Food> findByRestaurantId(Long restaurantId);

    @Query("SELECT f FROM Food f WHERE LOWER(f.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Food> searchByName(@Param("name") String name);

    List<Food> findByCategoryIgnoreCase(String category);

    List<Food> findByRestaurantIdAndAvailableTrue(Long restaurantId);

    List<Food> findByRestaurantIdAndCategoryIgnoreCase(Long restaurantId, String category);
}
