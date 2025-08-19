package com.example.forum.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AuthDtos {
    public static class LoginRequest {
        @Email @NotBlank
        public String email;
        @NotBlank @Size(min = 6, max = 100)
        public String password;
    }
    public static class RegisterRequest {
        @NotBlank @Size(min = 2, max = 100)
        public String name;
        @Email @NotBlank
        public String email;
        @NotBlank @Size(min = 6, max = 100)
        public String password;
    }
    public static class AuthResponse {
        public String token;
        public String tokenType = "Bearer";
        public AuthResponse(String token) { this.token = token; }
    }
}
