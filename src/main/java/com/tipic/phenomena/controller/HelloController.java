package com.tipic.phenomena.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // ESTA ES LA CLAVE
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
        return "¡Hola! El microservicio está funcionando correctamente.";
    }
}