package com.telugumoviequiz.telugumoviequizapp.dto;

import lombok.Data; // Lombok: Generates getters, setters, toString, equals, hashCode

@Data // Simple DTO for login request
public class LoginRequest {
    private String username;
    private String password;
}