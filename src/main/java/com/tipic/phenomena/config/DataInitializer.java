package com.tipic.phenomena.config;

import com.tipic.phenomena.repository.UserRepository;
import com.tipic.phenomena.model.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;


@Configuration
public class DataInitializer {


    @Bean
    CommandLineRunner initDataBase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if(userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                // Encriptamos la contraseña "admin123"
                admin.setPassword(passwordEncoder.encode("admin123"));

                userRepository.save(admin);
                System.out.println("Usuario administrador creado correctamente");


            }
        };
    }
}
