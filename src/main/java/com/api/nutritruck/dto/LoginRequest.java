package com.api.nutritruck.dto;

public record LoginRequest(
        String email,
        String senha
) {}
