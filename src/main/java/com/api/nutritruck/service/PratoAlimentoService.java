package com.api.nutritruck.service;

import com.api.nutritruck.dto.PratoAlimentoDTO;
import com.api.nutritruck.model.Alimento;
import com.api.nutritruck.model.Prato;
import com.api.nutritruck.model.PratoAlimento;
import com.api.nutritruck.repository.AlimentoRepository;
import com.api.nutritruck.repository.PratoAlimentoRepository;
import com.api.nutritruck.repository.PratoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PratoAlimentoService {

    private final PratoAlimentoRepository repository;
    private final PratoRepository pratoRepository;
    private final AlimentoRepository alimentoRepository;

    public PratoAlimentoService(PratoAlimentoRepository repository,
                                PratoRepository pratoRepository,
                                AlimentoRepository alimentoRepository) {
        this.repository = repository;
        this.pratoRepository = pratoRepository;
        this.alimentoRepository = alimentoRepository;
    }

    public List<PratoAlimentoDTO> listarPorPrato(Long pratoId) {
        return repository.findByPratoId(pratoId)
                .stream()
                .map(PratoAlimentoDTO::new)
                .collect(Collectors.toList());
    }

    public PratoAlimentoDTO adicionarAlimento(Long pratoId, Long alimentoId, Double quantidade) {

        if (quantidade == null) {
            throw new IllegalArgumentException("Quantidade em gramas não pode ser nula");
        }

        Prato prato = pratoRepository.findById(pratoId)
                .orElseThrow(() -> new RuntimeException("Prato não encontrado"));

        Alimento alimento = alimentoRepository.findById(alimentoId)
                .orElseThrow(() -> new RuntimeException("Alimento não encontrado"));

        PratoAlimento pa = new PratoAlimento();
        pa.setPrato(prato);
        pa.setAlimento(alimento);
        pa.setQuantidadeGramas(quantidade);

        return new PratoAlimentoDTO(repository.save(pa));
    }

    public void remover(Long id) {
        repository.deleteById(id);
    }
}