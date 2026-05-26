package com.tipic.phenomena.controller;

import com.tipic.phenomena.dto.LoginRequest;
import com.tipic.phenomena.model.User;
import com.tipic.phenomena.repository.UserRepository;
import com.tipic.phenomena.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;

    public AuthController(AuthService authService, UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        // 1. Buscamos al usuario en la base de datos
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // 2. Usamos nuestro servicio para validar y generar el token
        String token = authService.authenticate(request.getPassword(), user.getPassword(), user.getUsername());

        return ResponseEntity.ok(token);
    }
}