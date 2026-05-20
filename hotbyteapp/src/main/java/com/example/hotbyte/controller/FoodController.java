package com.example.hotbyte.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.hotbyte.entity.Food;
import com.example.hotbyte.service.FoodService;

@RestController
@RequestMapping("/food")
public class FoodController {

    @Autowired
    private FoodService service;


    @PostMapping("/add")
    public Food addFood(
            @RequestParam Long restaurantId,
            @RequestParam Long categoryId,
            @RequestBody Food food) {

        return service.addFood(
                restaurantId,
                categoryId,
                food
        );
    }


    @GetMapping("/all")
    public List<Food> getAll() {

        return service.getAll();

    }


    @GetMapping("/restaurant/{restaurantId}")
    public List<Food> getByRestaurant(
            @PathVariable Long restaurantId
    ) {

        return service.getByRestaurant(
                restaurantId
        );

    }


    @GetMapping("/category/{categoryId}")
    public List<Food> getByCategory(
            @PathVariable Long categoryId
    ) {

        return service.getByCategory(
                categoryId
        );

    }


    @GetMapping("/id/{id}")
    public Food getById(
            @PathVariable Long id
    ) {

        return service.get(id);

    }


    @PutMapping("/{id}")
    public Food update(
            @PathVariable Long id,
            @RequestBody Food food
    ) {

        return service.update(
                id,
                food
        );

    }


    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id
    ) {

        service.delete(id);

        return "Food deleted";

    }

}