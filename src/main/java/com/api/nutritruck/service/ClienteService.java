package com.api.nutritruck.service;

import com.api.nutritruck.model.Cliente;
import com.api.nutritruck.model.Role;
import com.api.nutritruck.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    public Cliente cadastrar(Cliente cliente) {

        if (clienteRepository.existsByEmail(cliente.getEmail())) {
            throw new RuntimeException("Email já cadastrado.");
        }

        if (cliente.getCpf() != null && clienteRepository.existsByCpf(cliente.getCpf())) {
            throw new RuntimeException("CPF já cadastrado.");
        }

        cliente.setRole(Role.CLIENTE);
        cliente.setAtivo(true);

        return clienteRepository.save(cliente);
    }

    public Cliente atualizar(Long id, Cliente cliente) {
        Cliente existente = buscarPorId(id);

        cliente.setIdUsuario(existente.getIdUsuario());
        cliente.setRole(existente.getRole());

        return clienteRepository.save(cliente);
    }



    public void desativar(Long id) {
        Cliente cliente = buscarPorId(id);
        cliente.setAtivo(false);
        clienteRepository.save(cliente);
    }

    // ✅ Login Google (simulado para TCC)
    public Cliente loginGoogle(String email, String nome, String googleId) {

        return clienteRepository.findByEmail(email)
                .orElseGet(() -> {
                    Cliente novo = new Cliente(nome, email, googleId);
                    novo.setRole(Role.CLIENTE);
                    novo.setAtivo(true);
                    return clienteRepository.save(novo);
                });
    }

    // 🔥 MÉTODO QUE FALTAVA
    public Cliente buscarPorEmail(String email) {
        return clienteRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Cliente não encontrado pelo email.")
                );
    }
}