package com.example.hotbyte.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.example.hotbyte.entity.User;
import com.example.hotbyte.repository.UserRepository;

import com.example.hotbyte.Exception.ResourceNotFoundException;
import com.example.hotbyte.Exception.BadRequestException;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User create(User user) {

        if (user.getFullName() == null || user.getFullName().isBlank()) {
            throw new BadRequestException("Name cannot be empty");
        }

        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new BadRequestException("Email cannot be empty");
        }

        return repo.save(user);
    }

    public User get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public User update(Long id, User updated) {

        User user = get(id);

        if (updated.getFullName() == null || updated.getFullName().isBlank()) {
            throw new BadRequestException("Name cannot be empty");
        }

        if (updated.getEmail() == null || updated.getEmail().isBlank()) {
            throw new BadRequestException("Email cannot be empty");
        }

        user.setFullName(updated.getFullName());
        user.setEmail(updated.getEmail());
        user.setPassword(updated.getPassword());

        return repo.save(user);
    }

    public void delete(Long id) {

        User user = get(id); 
        repo.delete(user);
    }
}