package com.tipic.phenomena.controller;

import com.tipic.phenomena.dto.RegisterRequest;
import com.tipic.phenomena.service.AuthService; // Importamos el servicio independiente
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.tipic.phenomena.model.User;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    // Spring inyecta el servicio automáticamente
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
        return "Usuario registrado";
    }
}