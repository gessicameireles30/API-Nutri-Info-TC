package com.api.nutritruck.service;

import com.api.nutritruck.dto.AlimentoDTO;
import com.api.nutritruck.dto.PratoNutricionalDTO;
import com.api.nutritruck.model.Prato;
import com.api.nutritruck.model.PratoAlimento;
import com.api.nutritruck.repository.PratoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PratoNutricionalService {

    private final PratoRepository pratoRepository;

    public PratoNutricionalService(PratoRepository pratoRepository) {
        this.pratoRepository = pratoRepository;
    }

    public PratoNutricionalDTO calcular(Long pratoId) {

        Prato prato = pratoRepository.findById(pratoId)
                .orElseThrow(() -> new RuntimeException("Prato não encontrado"));

        double calorias = 0;
        double carboidratos = 0;
        double proteinas = 0;
        double gorduras = 0;
        double sodio = 0;

        List<AlimentoDTO> alimentos = new ArrayList<>();

        for (PratoAlimento pa : prato.getPratoAlimentos()) {

            double qtd = pa.getQuantidadeGramas();

            calorias += (pa.getAlimento().getCalorias100g() * qtd) / 100;
            carboidratos += (pa.getAlimento().getCarboidratos100g() * qtd) / 100;
            proteinas += (pa.getAlimento().getProteinas100g() * qtd) / 100;
            gorduras += (pa.getAlimento().getGorduras100g() * qtd) / 100;
            sodio += (pa.getAlimento().getSodio100g() * qtd) / 100;

            alimentos.add(AlimentoDTO.from(pa.getAlimento(), qtd));
        }

        return new PratoNutricionalDTO(
                prato.getId(),
                prato.getNome(),
                calorias,
                carboidratos,
                proteinas,
                gorduras,
                sodio,
                alimentos
        );
    }
}