package com.api.nutritruck.service;

import com.api.nutritruck.dto.AlimentoDTO;
import com.api.nutritruck.dto.PratoDTO;
import com.api.nutritruck.model.Prato;
import com.api.nutritruck.model.PratoAlimento;
import com.api.nutritruck.model.RestricaoAlimentar;
import com.api.nutritruck.repository.PratoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PratoService {

    @Autowired
    private PratoRepository pratoRepository;

    // =========================
    // ✅ LISTAR TODOS OS PRATOS
    // =========================
    public List<Prato> listarTodos() {
        return pratoRepository.findAll();
    }

    // =========================
    // ✅ LISTAR TODOS EM DTO
    // =========================
    public List<PratoDTO> listarTodosDTO() {
        return pratoRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    // =========================
    // ✅ BUSCAR POR ID
    // =========================
    public Prato buscarPorId(Long id) {
        return pratoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prato não encontrado"));
    }

    // =========================
    // ✅ SALVAR PRATO
    // =========================
    public Prato salvar(Prato prato) {

        if (prato.getCategoriaPrato() == null) {
            throw new RuntimeException("Categoria do prato é obrigatória");
        }
        return pratoRepository.save(prato);
    }

    // =========================
    // ✅ ATUALIZAR PRATO
    // =========================
    public Prato atualizar(Long id, Prato prato) {
        Prato existente = buscarPorId(id);

        existente.setNome(prato.getNome());
        existente.setPreco(prato.getPreco());
        existente.setRestricaoAlimentar(prato.getRestricaoAlimentar());
        existente.setCategoriaPrato(prato.getCategoriaPrato());

        return pratoRepository.save(existente);
    }

    // =========================
    // ✅ DELETAR PRATO
    // =========================
    public void deletar(Long id) {
        if (!pratoRepository.existsById(id)) {
            throw new RuntimeException("Prato não encontrado para exclusão");
        }
        pratoRepository.deleteById(id);
    }

    // =========================
    // ✅ FILTRAR POR RESTRIÇÃO ALIMENTAR
    // =========================
    public List<PratoDTO> filtrarPorRestricao(String restricao) {

        RestricaoAlimentar tipo;
        try {
            tipo = RestricaoAlimentar.valueOf(restricao.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Restrição alimentar inválida");
        }

        return pratoRepository.findAll()
                .stream()
                .filter(prato -> atendeRestricao(prato, tipo))
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    // =========================
    // ✅ REGRA DE NEGÓCIO DE RESTRIÇÃO
    // =========================
    private boolean atendeRestricao(Prato prato, RestricaoAlimentar restricao) {

        List<PratoAlimento> ingredientes =
                prato.getPratoAlimentos() != null
                        ? prato.getPratoAlimentos()
                        : Collections.emptyList();

        return ingredientes.stream().noneMatch(pa -> {
            var alimento = pa.getAlimento();

            return switch (restricao) {
                case SEM_RESTRICAO -> false;
                case SEM_GLUTEN ->
                        Boolean.TRUE.equals(alimento.getContemGluten());

                case SEM_LACTOSE ->
                        Boolean.TRUE.equals(alimento.getContemLactose());

                case SEM_ACUCAR ->
                        Boolean.TRUE.equals(alimento.getContemAcucar());

                case VEGETARIANO ->
                        Boolean.TRUE.equals(alimento.getOrigemAnimal());

                case VEGANO ->
                        Boolean.TRUE.equals(alimento.getOrigemAnimal())
                                || Boolean.TRUE.equals(alimento.getContemLactose());

                case BAIXO_SODIO ->
                        alimento.getSodio100g() != null
                                && alimento.getSodio100g() > 200;
            };
        });
    }

    // =========================
    // ✅ CONVERTER PARA DTO
    // =========================
    private PratoDTO converterParaDTO(Prato prato) {

        List<AlimentoDTO> alimentosDTO =
                prato.getPratoAlimentos() == null
                        ? List.of()
                        : prato.getPratoAlimentos()
                        .stream()
                        .map(pa ->
                                AlimentoDTO.from(
                                        pa.getAlimento(),
                                        pa.getQuantidadeGramas()
                                )
                        )
                        .collect(Collectors.toList());

        return PratoDTO.from(prato, alimentosDTO);
    }
}