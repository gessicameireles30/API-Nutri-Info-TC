package com.api.nutritruck.controlles;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cliente")
public class TestController {

    @GetMapping("/api/teste")
    public String teste(Authentication authentication) {
        return "Usuário autenticado: " + authentication.getName();
    }
}