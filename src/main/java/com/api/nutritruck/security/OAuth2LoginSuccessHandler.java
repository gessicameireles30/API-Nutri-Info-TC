package com.api.nutritruck.security;

import com.api.nutritruck.model.Usuario;
import com.api.nutritruck.repository.UsuarioRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class OAuth2LoginSuccessHandler
        implements org.springframework.security.web.authentication.AuthenticationSuccessHandler {

    private final JwtService jwtService;
    private final UsuarioRepository usuarioRepository;

    public OAuth2LoginSuccessHandler(JwtService jwtService,
                                     UsuarioRepository usuarioRepository) {
        this.jwtService = jwtService;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {

        OAuth2User user = (OAuth2User) authentication.getPrincipal();
        String email = user.getAttribute("email");

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow();

        String role = usuario.getRole().name();

        String token = jwtService.generateToken(usuario.getEmail(), role);




        String redirectUrl = "http://localhost:4200/login/callback?token=" + token;
        response.sendRedirect(redirectUrl);
    }
}
