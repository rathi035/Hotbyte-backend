package com.example.hotbyte.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.hotbyte.entity.Review;
import com.example.hotbyte.service.ReviewService;

@RestController
@RequestMapping("/review")
public class ReviewController {

    @Autowired
    private ReviewService service;

    @PostMapping("/add")
    public Review add(@RequestParam Long userId,
                      @RequestParam Long restaurantId,
                      @RequestBody Review review) {
        return service.add(userId, restaurantId, review);
    }

    @GetMapping("/{id}")
    public Review get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping("/all")
    public List<Review> getAll() {
        return service.getAll();
    }

    @GetMapping("/restaurant/{restaurantId}")
    public List<Review> getByRestaurant(@PathVariable Long restaurantId) {
        return service.getByRestaurant(restaurantId);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Review deleted";
    }
}
