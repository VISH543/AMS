package com.example.backend.dto;

import java.time.LocalDate;

public class UserSignupRequest {
    public String password;
    public String role;
    public String customerCategory;

    public Long phone;
    public String emailId;
    public String address1;
    public String address2;
    public String city;
    public String state;
    public String country;
    public Integer zipCode;

    public LocalDate dob;
}
