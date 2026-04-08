package com.api.nutritruck.service;

import com.api.nutritruck.dto.InformacaoNutricionalDTO;
import com.api.nutritruck.model.PratoAlimento;
import com.api.nutritruck.model.RestricaoAlimentar;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestricaoAlimentarService {

    private static final double LIMITE_SODIO = 200.0;

    public boolean atendeRestricoes(
            List<PratoAlimento> pratoAlimentos,
            List<RestricaoAlimentar> restricoes,
            InformacaoNutricionalDTO nutricao) {

        if (restricoes == null || restricoes.isEmpty()) {
            return true;
        }

        for (RestricaoAlimentar restricao : restricoes) {

            switch (restricao) {

                case SEM_GLUTEN:
                    if (pratoAlimentos.stream()
                            .anyMatch(pa -> Boolean.TRUE.equals(pa.getAlimento().getContemGluten()))) {
                        return false;
                    }
                    break;

                case SEM_LACTOSE:
                    if (pratoAlimentos.stream()
                            .anyMatch(pa -> Boolean.TRUE.equals(pa.getAlimento().getContemLactose()))) {
                        return false;
                    }
                    break;

                case SEM_ACUCAR:
                    if (pratoAlimentos.stream()
                            .anyMatch(pa -> Boolean.TRUE.equals(pa.getAlimento().getContemAcucar()))) {
                        return false;
                    }
                    break;

                case VEGETARIANO:
                    if (pratoAlimentos.stream()
                            .anyMatch(pa -> Boolean.TRUE.equals(pa.getAlimento().getOrigemAnimal()))) {
                        return false;
                    }
                    break;

                case VEGANO:
                    if (pratoAlimentos.stream()
                            .anyMatch(pa ->
                                    Boolean.TRUE.equals(pa.getAlimento().getOrigemAnimal()) ||
                                            Boolean.TRUE.equals(pa.getAlimento().getContemLactose()))) {
                        return false;
                    }
                    break;

                case BAIXO_SODIO:
                    if (nutricao != null && nutricao.getSodio() != null && nutricao.getSodio() > LIMITE_SODIO) {
                        return false;
                    }
                    break;
            }
        }

        return true;
    }
}