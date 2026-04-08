package com.api.nutritruck.dto;

import com.api.nutritruck.model.Cliente;

public record ClienteDTO(
        Long id,
        String nome,
        String email,
        String telefone,
        String cpf,
        boolean primeiroAcesso,
        boolean ativo
) {

    public static ClienteDTO from(Cliente cliente) {
        return new ClienteDTO(
                cliente.getIdUsuario(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getTelefone(),
                cliente.getCpf(),
                cliente.isPrimeiroAcesso(),
                cliente.isAtivo()
        );
    }
}