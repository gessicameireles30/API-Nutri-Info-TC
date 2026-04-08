package com.api.nutritruck.service;

import com.api.nutritruck.model.Alimento;
import com.api.nutritruck.repository.AlimentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlimentoService {

    private final AlimentoRepository alimentoRepository;

    public AlimentoService(AlimentoRepository alimentoRepository) {
        this.alimentoRepository = alimentoRepository;
    }

    public List<Alimento> listarTodos() {
        return alimentoRepository.findAll();
    }

    public Alimento buscarPorId(Long id) {
        return alimentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alimento não encontrado"));
    }

    public Alimento salvar(Alimento alimento) {
        return alimentoRepository.save(alimento);
    }

    public Alimento atualizar(Long id, Alimento alimento) {
        Alimento existente = buscarPorId(id);

        existente.setNome(alimento.getNome());
        existente.setCalorias100g(alimento.getCalorias100g());
        existente.setCarboidratos100g(alimento.getCarboidratos100g());
        existente.setProteinas100g(alimento.getProteinas100g());
        existente.setGorduras100g(alimento.getGorduras100g());
        existente.setFibras100g(alimento.getFibras100g());
        existente.setSodio100g(alimento.getSodio100g());

        return alimentoRepository.save(existente);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        alimentoRepository.deleteById(id);
    }

    // ✅ filtros nutricionais
    public List<Alimento> filtrarPorGordura(Double maxGordura) {
        return alimentoRepository.filtrarPorGordura(maxGordura);
    }

    public List<Alimento> filtrarPorProteina(Double minProteina) {
        return alimentoRepository.filtrarPorProteina(minProteina);
    }
}