package com.api.nutritruck.controlles;

import com.api.nutritruck.dto.GoogleLoginRequest;
import com.api.nutritruck.dto.LoginRequest;
import com.api.nutritruck.dto.LoginResponse;
import com.api.nutritruck.model.Cliente;
import com.api.nutritruck.repository.ClienteRepository;
import com.api.nutritruck.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final ClienteRepository clienteRepository; // <- declare aqui

    public AuthController(AuthService authService, ClienteRepository clienteRepository) {
        this.authService = authService;
        this.clienteRepository = clienteRepository; // <- injete no construtor
    }
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.autenticar(request);
    }


    @PostMapping("/google")
    public LoginResponse loginGoogle(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        return authService.loginGoogle(email);
    }


}

