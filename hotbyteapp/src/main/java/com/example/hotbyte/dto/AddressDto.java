package com.example.hotbyte.dto;

import jakarta.validation.constraints.NotBlank;

public class AddressDto {

    private Long id;

    @NotBlank(message = "Street required")
    private String street;

    @NotBlank(message = "City required")
    private String city;

    @NotBlank(message = "Pincode required")
    private String pincode;

    public AddressDto() {}

    public AddressDto(Long id, String street, String city, String pincode) {
        this.id = id;
        this.street = street;
        this.city = city;
        this.pincode = pincode;
    }

    public Long getId() { return id; }
    public String getStreet() { return street; }
    public String getCity() { return city; }
    public String getPincode() { return pincode; }

    public void setId(Long id) { this.id = id; }
    public void setStreet(String street) { this.street = street; }
    public void setCity(String city) { this.city = city; }
    public void setPincode(String pincode) { this.pincode = pincode; }
}