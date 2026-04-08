package com.api.nutritruck.service;

import com.api.nutritruck.dto.IngredienteDTO;
import com.api.nutritruck.model.Ingrediente;
import com.api.nutritruck.repository.IngredienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class IngredienteService {

    private final IngredienteRepository repository;

    public IngredienteService(IngredienteRepository repository) {
        this.repository = repository;
    }

    public List<IngredienteDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(IngredienteDTO::new)
                .collect(Collectors.toList());
    }

    public IngredienteDTO buscarPorId(Long id) {
        Ingrediente ingrediente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingrediente não encontrado"));
        return new IngredienteDTO(ingrediente);
    }

    public IngredienteDTO salvar(Ingrediente ingrediente) {
        return new IngredienteDTO(repository.save(ingrediente));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public List<IngredienteDTO> filtrarPorRestricao(String restricao) {
        return repository.filtrarPorRestricao(restricao.toUpperCase())
                .stream()
                .map(IngredienteDTO::new)
                .collect(Collectors.toList());
    }
}