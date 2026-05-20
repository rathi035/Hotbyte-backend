package com.example.hotbyte.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "category")
    private List<Food> foods;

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

    public List<Food> getFoods() { 
    	return foods; 
    	}
    public void setFoods(List<Food> foods) {
    	this.foods = foods;
    	}
}