package com.example.hotbyte.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.hotbyte.entity.Restaurant;
import com.example.hotbyte.service.RestaurantService;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {

    @Autowired
    private RestaurantService service;

    @PostMapping
    public Restaurant create(@RequestBody Restaurant restaurant) {
        return service.create(restaurant);
    }

    @GetMapping
    public List<Restaurant> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Restaurant get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public Restaurant update(
            @PathVariable Long id,
            @RequestBody Restaurant restaurant) {

        return service.update(id, restaurant);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {

        service.delete(id);

        return "Restaurant deleted successfully";
    }
}