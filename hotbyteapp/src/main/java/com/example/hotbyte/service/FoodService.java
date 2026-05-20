package com.example.hotbyte.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.example.hotbyte.entity.Food;
import com.example.hotbyte.entity.Category;
import com.example.hotbyte.entity.Restaurant;

import com.example.hotbyte.repository.FoodRepository;
import com.example.hotbyte.repository.RestaurantRepository;
import com.example.hotbyte.repository.CategoryRepository;

import com.example.hotbyte.Exception.ResourceNotFoundException;

@Service
public class FoodService {

    @Autowired
    private FoodRepository foodRepo;

    @Autowired
    private RestaurantRepository restaurantRepo;

    @Autowired
    private CategoryRepository categoryRepo;

    public Food addFood(
            Long restaurantId,
            Long categoryId,
            Food food){

        Restaurant restaurant=
                restaurantRepo.findById(
                        restaurantId
                )
                .orElseThrow(()->
                        new ResourceNotFoundException(
                                "Restaurant not found"
                        ));

        Category category=
                categoryRepo.findById(
                        categoryId
                )
                .orElseThrow(()->
                        new ResourceNotFoundException(
                                "Category not found"
                        ));

        food.setRestaurant(
                restaurant
        );

        food.setCategory(
                category
        );

        return foodRepo.save(
                food
        );
    }

    public Food get(Long id){

        return foodRepo.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException(
                                "Food not found"
                        ));
    }

    public List<Food> getAll(){

        return foodRepo.findAll();
    }

    public List<Food> getByRestaurant(
            Long restaurantId){

        return foodRepo.findAll()
                .stream()
                .filter(f->
                        f.getRestaurant()
                        .getId()
                        .equals(
                                restaurantId
                        )
                )
                .toList();
    }

    public List<Food> getByCategory(
            Long categoryId){

        return foodRepo.findAll()
                .stream()
                .filter(f->
                        f.getCategory()
                        .getId()
                        .equals(
                                categoryId
                        )
                )
                .toList();
    }

    public List<Food> searchFood(
            String keyword){

        return foodRepo.findAll()
                .stream()
                .filter(f->
                        f.getName()
                        .toLowerCase()
                        .contains(
                                keyword.toLowerCase()
                        )
                )
                .toList();
    }

    public Food update(
            Long id,
            Food updated){

        Food food=get(id);

        food.setName(
                updated.getName()
        );

        food.setPrice(
                updated.getPrice()
        );

        food.setImageUrl(
                updated.getImageUrl()
        );

        return foodRepo.save(
                food
        );
    }

    public void delete(Long id){

        foodRepo.deleteById(
                id
        );
    }

}