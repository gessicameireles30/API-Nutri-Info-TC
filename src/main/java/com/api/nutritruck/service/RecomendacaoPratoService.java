package com.api.nutritruck.service;

import com.api.nutritruck.dto.PratoDTO;
import com.api.nutritruck.model.Prato;
import com.api.nutritruck.repository.PratoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecomendacaoPratoService {

    private final PratoRepository pratoRepository;

    public RecomendacaoPratoService(PratoRepository pratoRepository) {
        this.pratoRepository = pratoRepository;
    }

    public List<PratoDTO> recomendar(String perfil) {

        List<Prato> pratos = pratoRepository.filtrarPorRestricao(perfil);

        return pratos.stream()
                .map(prato -> PratoDTO.from(prato, List.of()))
                .toList();
    }
}