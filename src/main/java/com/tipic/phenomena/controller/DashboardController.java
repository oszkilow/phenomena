package com.tipic.phenomena.controller;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;

public class DashboardController {

    @GetMapping("/dashboard")
    public String getdashboard() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return "Bienvenido al panel privado," + username + "Has encendido con exito usando jwt.";

    }
}
