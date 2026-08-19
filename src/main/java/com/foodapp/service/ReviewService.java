package com.foodapp.service;

import com.foodapp.dto.ReviewRequest;
import com.foodapp.entity.Food;
import com.foodapp.entity.Restaurant;
import com.foodapp.entity.Review;
import com.foodapp.entity.User;
import com.foodapp.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final RestaurantService restaurantService;
    private final FoodService foodService;

    public ReviewService(ReviewRepository reviewRepository, RestaurantService restaurantService, FoodService foodService) {
        this.reviewRepository = reviewRepository;
        this.restaurantService = restaurantService;
        this.foodService = foodService;
    }

    public Review save(User user, ReviewRequest request) {
        Restaurant restaurant = restaurantService.findById(request.restaurantId());
        Food food = request.foodId() == null ? null : foodService.findById(request.foodId());
        return reviewRepository.save(Review.builder()
                .user(user)
                .restaurant(restaurant)
                .food(food)
                .rating(request.rating())
                .comment(request.comment())
                .build());
    }

    public List<Review> findByRestaurant(Long restaurantId) {
        return reviewRepository.findByRestaurantId(restaurantId);
    }
}
