package com.tipic.phenomena.service;

import com.tipic.phenomena.security.JwtService;
import org.springframework.stereotype.Service; // <-- ESTO ES LO QUE FALTA
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;

    }
    public String authenticate(String rawPassword, String encodedPassword,String username) {
        // Esta línea es la magia: compara la contraseña plana con la encriptada
        if (passwordEncoder.matches(rawPassword, encodedPassword)) {
            return jwtService.generateToken(username);

        }
        throw new RuntimeException("Credenciales invalidas");

    }
}
