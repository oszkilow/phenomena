package com.tipic.phenomena.dto;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
    private String email;
}


