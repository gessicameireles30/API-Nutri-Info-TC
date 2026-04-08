package com.api.nutritruck.dto;

import java.util.List;

public record PratoNutricionalDTO(
        Long idPrato,
        String nome,
        Double caloriasTotais,
        Double carboidratosTotais,
        Double proteinasTotais,
        Double gordurasTotais,
        Double sodioTotal,
        List<AlimentoDTO> alimentos
) {}