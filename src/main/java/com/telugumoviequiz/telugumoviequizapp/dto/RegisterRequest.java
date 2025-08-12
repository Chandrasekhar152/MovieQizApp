package com.telugumoviequiz.telugumoviequizapp.dto;

import lombok.Data; // Lombok: Generates getters, setters, toString, equals, hashCode

@Data // Simple DTO for registration request
public class RegisterRequest {
    private String username;
    private String email;
    private String password; // The raw password from the user
}