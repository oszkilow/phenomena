package com.tipic.phenomena.config;

import com.tipic.phenomena.model.User;
import com.tipic.phenomena.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor para inyectar las dependencias
    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // 1. Limpiamos cualquier residuo previo en la tabla
        userRepository.deleteAll();

        System.out.println("Cargando 8 clientes de prueba en H2...");

        // 2. Registramos los 8 clientes limpios
        for (int i = 1; i <= 8; i++) {
            User cliente = new User();
            cliente.setUsername("cliente" + i);
            cliente.setPassword(passwordEncoder.encode("pass" + i));
            cliente.setEmail("cliente" + i + "@phenomena.com");

            userRepository.save(cliente);
        }

        System.out.println("¡Los 8 clientes han sido creados con éxito!");
    }
} // <--- Esta llave cierra la clase DataInitializer. ¡Es fundamental!