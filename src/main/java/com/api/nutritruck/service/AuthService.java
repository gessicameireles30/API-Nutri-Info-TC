package com.api.nutritruck.service;


import com.api.nutritruck.dto.LoginRequest;
import com.api.nutritruck.dto.LoginResponse;
import com.api.nutritruck.model.Cliente;
import com.api.nutritruck.model.Usuario;
import com.api.nutritruck.repository.ClienteRepository;
import com.api.nutritruck.repository.FuncionarioRepository;
import com.api.nutritruck.repository.UsuarioRepository;
import com.api.nutritruck.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {


    private final ClienteRepository clienteRepository;
    private final FuncionarioRepository funcionarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    public AuthService(ClienteRepository clienteRepository, PasswordEncoder passwordEncoder, JwtService jwtService,
                       FuncionarioRepository funcionarioRepository) {
        this.clienteRepository = clienteRepository;
        this.funcionarioRepository = funcionarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }


    public LoginResponse autenticar(LoginRequest request) {

        var clienteOpt = clienteRepository.findByEmail(request.email());

        if (clienteOpt.isPresent()) {
            Cliente cliente = clienteOpt.get();

            if (!passwordEncoder.matches(request.senha(), cliente.getSenha())) {
                throw new RuntimeException("Senha inválida");
            }

            String token = jwtService.generateToken(
                    cliente.getEmail(),
                    cliente.getRole().name()
            );

            return new LoginResponse(token, cliente.getEmail(), cliente.getNome());
        }

        var funcionarioOpt = funcionarioRepository.findByEmail(request.email());

        if (funcionarioOpt.isPresent()) {
            var funcionario = funcionarioOpt.get();

            if (!passwordEncoder.matches(request.senha(), funcionario.getSenha())) {
                throw new RuntimeException("Senha inválida");
            }

            String token = jwtService.generateToken(
                    funcionario.getEmail(),
                    funcionario.getRole().name()
            );

            return new LoginResponse(token, funcionario.getEmail(), funcionario.getNome());
        }

        throw new RuntimeException("Usuário não encontrado");
    }


    public LoginResponse loginGoogle(String email) {


        Cliente cliente = clienteRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Cliente Google não encontrado"));




        String token = jwtService.generateToken(cliente.getEmail(), cliente.getRole().name());


        return new LoginResponse(token, cliente.getEmail(), cliente.getNome());
    }




    public Cliente registrar(Cliente cliente) {
        cliente.setSenha(passwordEncoder.encode(cliente.getSenha()));
        return clienteRepository.save(cliente);
    }




}
