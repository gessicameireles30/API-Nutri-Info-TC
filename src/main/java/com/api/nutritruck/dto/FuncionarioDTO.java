package com.api.nutritruck.dto;

public record FuncionarioDTO(
        Long id,
        String nome,
        String email,
        String telefone,
        String funcao
) {}