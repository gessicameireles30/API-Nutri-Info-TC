package com.api.nutritruck.dto;

public record UsuarioDTO(
        Long idUsuario,
        String nome,
        String email,
        String senha,
        String telefone,
        String role
) {}