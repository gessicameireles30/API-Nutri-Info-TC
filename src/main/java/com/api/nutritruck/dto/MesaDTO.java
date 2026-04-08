package com.api.nutritruck.dto;

import com.api.nutritruck.model.Mesa;

public record MesaDTO(
        Long idMesa,
        Integer numeroMesa,
        String codigoQr,
        String status,
        Integer quantidadePessoas
) {
    public static MesaDTO from(Mesa mesa) {
        return new MesaDTO(
                mesa.getIdMesa(),
                mesa.getNumeroMesa(),
                mesa.getCodigoQr(),
                mesa.getStatus().name(), // caso status seja enum
                mesa.getQuantidadePessoas()
        );
    }
}