package com.api.nutritruck.dto;


public record LoginResponse(
        String token,
        String email,
        String nome
) {}
