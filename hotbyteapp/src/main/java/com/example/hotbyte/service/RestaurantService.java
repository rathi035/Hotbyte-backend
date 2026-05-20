package com.example.hotbyte.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.example.hotbyte.entity.Restaurant;
import com.example.hotbyte.repository.RestaurantRepository;

import com.example.hotbyte.Exception.ResourceNotFoundException;
import com.example.hotbyte.Exception.BadRequestException;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepository repo;

    public Restaurant create(Restaurant r) {

        if (r.getName() == null || r.getName().isBlank()) {
            throw new BadRequestException("Restaurant name cannot be empty");
        }

        return repo.save(r);
    }

    public Restaurant get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id: " + id));
    }
    public List<Restaurant> getAll() {
        return repo.findAll();
    }

    public Restaurant update(Long id, Restaurant updated) {

        Restaurant r = get(id);

        if (updated.getName() == null || updated.getName().isBlank()) {
            throw new BadRequestException("Restaurant name cannot be empty");
        }

        r.setName(updated.getName());
        r.setAddress(updated.getAddress());

        return repo.save(r);
    }

    public void delete(Long id) {
        Restaurant r = get(id); // ensure exists
        repo.delete(r);
    }
}