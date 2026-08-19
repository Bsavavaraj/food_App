package com.foodapp.controller;

import com.foodapp.dto.ReviewRequest;
import com.foodapp.entity.Review;
import com.foodapp.entity.User;
import com.foodapp.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public Review create(@AuthenticationPrincipal User user, @Valid @RequestBody ReviewRequest request) {
        return reviewService.save(user, request);
    }

    @GetMapping("/{restaurantId}")
    public List<Review> byRestaurant(@PathVariable Long restaurantId) {
        return reviewService.findByRestaurant(restaurantId);
    }
}
