package com.example.hotbyte.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.example.hotbyte.entity.Review;
import com.example.hotbyte.entity.User;
import com.example.hotbyte.entity.Restaurant;
import com.example.hotbyte.repository.ReviewRepository;
import com.example.hotbyte.repository.UserRepository;
import com.example.hotbyte.repository.RestaurantRepository;

import com.example.hotbyte.Exception.ResourceNotFoundException;
import com.example.hotbyte.Exception.BadRequestException;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private RestaurantRepository restaurantRepo;

    public Review add(Long userId, Long restaurantId, Review review) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Restaurant restaurant = restaurantRepo.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id: " + restaurantId));

        if (review.getRating() < 1 || review.getRating() > 5) {
            throw new BadRequestException("Rating must be between 1 and 5");
        }

        review.setUser(user);
        review.setRestaurant(restaurant);

        return reviewRepo.save(review);
    }

    public Review get(Long id) {
        return reviewRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found with id: " + id));
    }

    public List<Review> getAll() {
        return reviewRepo.findAll();
    }

    public List<Review> getByRestaurant(Long restaurantId) {

  
        restaurantRepo.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id: " + restaurantId));

        return reviewRepo.findByRestaurantId(restaurantId);
    }

    public void delete(Long id) {
        Review review = get(id); 
        reviewRepo.delete(review);
    }
}