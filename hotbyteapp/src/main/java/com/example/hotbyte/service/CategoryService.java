package com.example.hotbyte.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.example.hotbyte.Exception.ResourceNotFoundException;
import com.example.hotbyte.entity.Category;
import com.example.hotbyte.repository.CategoryRepository;


@Service
public class CategoryService {

    @Autowired
    private CategoryRepository repo;

    public Category create(Category c) {

        if (c.getName() == null || c.getName().isBlank()) {
            throw new ResourceNotFoundException("Category name cannot be empty");
        }

        return repo.save(c);
    }

    public Category get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
    }

    public List<Category> getAll() {
        return repo.findAll();
    }

    public Category update(Long id, Category updated) {

        Category category = get(id);

        category.setName(updated.getName());

        return repo.save(category);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}