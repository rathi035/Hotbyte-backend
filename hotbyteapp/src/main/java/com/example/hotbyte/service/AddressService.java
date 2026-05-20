package com.example.hotbyte.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import com.example.hotbyte.Exception.ResourceNotFoundException;
import com.example.hotbyte.entity.Address;
import com.example.hotbyte.entity.User;
import com.example.hotbyte.repository.AddressRepository;
import com.example.hotbyte.repository.UserRepository;
import com.example.hotbyte.dto.AddressDto;

@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepo;

    @Autowired
    private UserRepository userRepo;

    // ✅ ADD ADDRESS
    public AddressDto add(Long userId, AddressDto dto) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Address address = new Address();
        address.setStreet(dto.getStreet());
        address.setCity(dto.getCity());
        address.setPincode(dto.getPincode());
        address.setUser(user);

        Address saved = addressRepo.save(address);

        return mapToDto(saved);
    }

    // ✅ GET ONE
    public AddressDto get(Long id) {
        Address address = addressRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found"));

        return mapToDto(address);
    }

    // ✅ GET ALL
    public List<AddressDto> getAll() {
        return addressRepo.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    // ✅ GET BY USER
    public List<AddressDto> getByUser(Long userId) {
        return addressRepo.findByUserId(userId)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    // ✅ UPDATE
    public AddressDto update(Long id, AddressDto dto) {

        Address address = addressRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found"));

        address.setStreet(dto.getStreet());
        address.setCity(dto.getCity());
        address.setPincode(dto.getPincode());

        return mapToDto(addressRepo.save(address));
    }

    // ✅ DELETE
    public void delete(Long id) {
        if (!addressRepo.existsById(id)) {
            throw new ResourceNotFoundException("Address not found");
        }
        addressRepo.deleteById(id);
    }

    // 🔥 MAPPER METHOD
    private AddressDto mapToDto(Address address) {
        return new AddressDto(
                address.getId(),
                address.getStreet(),
                address.getCity(),
                address.getPincode()
        );
    }
}