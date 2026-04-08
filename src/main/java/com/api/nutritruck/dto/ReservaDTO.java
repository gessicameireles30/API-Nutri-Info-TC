package com.api.nutritruck.dto;

import com.api.nutritruck.model.Reserva;

import java.time.LocalDate;
import java.time.LocalTime;

public record ReservaDTO(
        Long idReserva,
        String status,
        LocalDate data,
        LocalTime horario,
        Integer quantidadePessoas,
        ClienteDTO cliente,
        MesaDTO mesa
) {
    public static ReservaDTO from(Reserva reserva) {
        return new ReservaDTO(
                reserva.getId(),
                reserva.getStatus().name(),
                reserva.getDataReserva(),
                reserva.getHorario(),
                reserva.getQuantidadePessoas(),
                ClienteDTO.from(reserva.getCliente()),
                MesaDTO.from(reserva.getMesa())
        );
    }
}