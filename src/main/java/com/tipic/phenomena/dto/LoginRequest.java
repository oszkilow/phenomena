package com.tipic.phenomena.dto;


import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginRequest {

    @Size(min = 5, message = "El usuario debe tener al menos 5 caracteres")
    private String username;


    @Size(min = 5, message = "La contraseña debe tener al menos 5 caracteres")
    private String password;

}
