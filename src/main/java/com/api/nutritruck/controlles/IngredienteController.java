package com.api.nutritruck.controlles;

import com.api.nutritruck.dto.IngredienteDTO;
import com.api.nutritruck.model.Ingrediente;
import com.api.nutritruck.service.IngredienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ingredientes")
public class IngredienteController {

    private final IngredienteService service;

    public IngredienteController(IngredienteService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<IngredienteDTO>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<IngredienteDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<IngredienteDTO> salvar(@RequestBody Ingrediente ingrediente) {
        return ResponseEntity.ok(service.salvar(ingrediente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/restricao")
    public ResponseEntity<List<IngredienteDTO>> filtrarPorRestricao(@RequestParam String tipo) {
        return ResponseEntity.ok(service.filtrarPorRestricao(tipo));
    }
}