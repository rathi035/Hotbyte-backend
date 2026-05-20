package com.example.hotbyte.dto;

import jakarta.validation.constraints.*;

public class RestaurantDto {

    private Long id;

    @NotBlank(message = "Restaurant name required")
    private String name;

    @NotBlank(message = "Location required")
    private String location;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}