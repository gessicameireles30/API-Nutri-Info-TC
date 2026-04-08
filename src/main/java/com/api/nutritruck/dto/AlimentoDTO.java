package com.api.nutritruck.dto;

import com.api.nutritruck.model.Alimento;

public record AlimentoDTO(
        Long id,
        String nome,
        Double quantidadeGramas,
        Double calorias,
        Double carboidratos,
        Double proteinas,
        Double gorduras,
        Double fibras,
        Double sodio
) {

    public static AlimentoDTO from(Alimento alimento, Double quantidadeGramas) {

        double fator = quantidadeGramas / 100;

        return new AlimentoDTO(
                alimento.getId(),
                alimento.getNome(),
                quantidadeGramas,
                alimento.getCalorias100g() * fator,
                alimento.getCarboidratos100g() * fator,
                alimento.getProteinas100g() * fator,
                alimento.getGorduras100g() * fator,
                alimento.getFibras100g() * fator,
                alimento.getSodio100g() * fator
        );
    }
}