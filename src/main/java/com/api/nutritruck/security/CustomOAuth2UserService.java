package com.api.nutritruck.security;

import com.api.nutritruck.model.Cliente;
import com.api.nutritruck.model.Role;
import com.api.nutritruck.repository.UsuarioRepository;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UsuarioRepository repository;

    public CustomOAuth2UserService(UsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {

        OAuth2User oAuth2User = super.loadUser(userRequest);

        String email = oAuth2User.getAttribute("email");
        String nome = oAuth2User.getAttribute("name");

        repository.findByEmail(email).orElseGet(() -> {
            Cliente novo = new Cliente();
            novo.setEmail(email);
            novo.setNome(nome);
            novo.setRole(Role.CLIENTE);
            novo.setProvider(userRequest.getClientRegistration().getRegistrationId());
            return repository.save(novo);
        });

        return oAuth2User;
    }
}