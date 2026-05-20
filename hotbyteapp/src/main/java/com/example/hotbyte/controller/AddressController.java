package com.example.hotbyte.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.hotbyte.dto.AddressDto;
import com.example.hotbyte.service.AddressService;

@RestController
@RequestMapping("/address")
public class AddressController {

    @Autowired
    private AddressService service;

    // ✅ ADD ADDRESS
    @PostMapping("/add")
    public AddressDto add(
            @RequestParam Long userId,
            @RequestBody AddressDto dto) {

        return service.add(userId, dto);
    }

    // ✅ GET ALL
    @GetMapping("/all")
    public List<AddressDto> getAll() {
        return service.getAll();
    }

    // ✅ GET BY ID
    @GetMapping("/id/{id}")
    public AddressDto get(@PathVariable Long id) {
        return service.get(id);
    }

    // ✅ GET BY USER
    @GetMapping("/user/{userId}")
    public List<AddressDto> getByUser(@PathVariable Long userId) {
        return service.getByUser(userId);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public AddressDto update(
            @PathVariable Long id,
            @RequestBody AddressDto dto) {

        return service.update(id, dto);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Address deleted successfully";
    }
}