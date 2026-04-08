package com.api.nutritruck.service;

import com.api.nutritruck.dto.InformacaoNutricionalDTO;
import com.api.nutritruck.model.Alimento;
import com.api.nutritruck.model.PratoAlimento;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalculoNutricionalService {

    public InformacaoNutricionalDTO calcular(List<PratoAlimento> ingredientes) {

        InformacaoNutricionalDTO total = new InformacaoNutricionalDTO();

        double calorias = 0;
        double carboidratos = 0;
        double proteinas = 0;
        double gorduras = 0;
        double fibras = 0;
        double sodio = 0;

        for (PratoAlimento item : ingredientes) {

            double fator = item.getQuantidadeGramas() / 100;

            Alimento ing = item.getAlimento();

            calorias += ing.getCalorias100g() * fator;
            carboidratos += ing.getCarboidratos100g() * fator;
            proteinas += ing.getProteinas100g() * fator;
            gorduras += ing.getGorduras100g() * fator;
            fibras += ing.getFibras100g() * fator;
            sodio += ing.getSodio100g() * fator;
        }

        total.setCalorias((double) Math.round(calorias));
        total.setCarboidratos(arredondar(carboidratos));
        total.setProteinas(arredondar(proteinas));
        total.setGorduras(arredondar(gorduras));
        total.setFibras(arredondar(fibras));
        total.setSodio(arredondar(sodio));

        return total;
    }

    private double arredondar(double valor) {
        return Math.round(valor * 10.0) / 10.0;
    }
}