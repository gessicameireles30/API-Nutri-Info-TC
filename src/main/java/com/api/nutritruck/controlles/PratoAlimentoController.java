package com.api.nutritruck.controlles;

import com.api.nutritruck.dto.PratoAlimentoDTO;
import com.api.nutritruck.model.PratoAlimento;
import com.api.nutritruck.service.PratoAlimentoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/pratos-alimentos")
public class PratoAlimentoController {

    private final PratoAlimentoService service;

    public PratoAlimentoController(PratoAlimentoService service) {
        this.service = service;
    }

    // Listar todos os alimentos de um prato específico
    @GetMapping("/prato/{pratoId}")
    public ResponseEntity<List<PratoAlimentoDTO>> listarPorPrato(@PathVariable Long pratoId) {
        return ResponseEntity.ok(service.listarPorPrato(pratoId));
    }

    // Criar um novo PratoAlimento
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PratoAlimentoDTO> criar(@Valid @RequestBody PratoAlimentoRequest request) {
        PratoAlimentoDTO salvo = service.adicionarAlimento(
                request.getPratoId(),
                request.getAlimentoId(),
                request.getQuantidadeEmGramas()
        );
        return ResponseEntity.ok(salvo);
    }

    // Remover um PratoAlimento pelo id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        service.remover(id);
        return ResponseEntity.noContent().build();
    }

    // Tratamento de erros de validação
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );
        return ResponseEntity.badRequest().body(errors);
    }

    // Classe interna para receber JSON do POST
    public static class PratoAlimentoRequest {

        @NotNull(message = "Id do prato é obrigatório")
        private Long pratoId;

        @NotNull(message = "Id do alimento é obrigatório")
        private Long alimentoId;

        @NotNull(message = "Quantidade em gramas é obrigatória")
        private Double quantidadeEmGramas;

        // Getters e setters
        public Long getPratoId() {
            return pratoId;
        }

        public void setPratoId(Long pratoId) {
            this.pratoId = pratoId;
        }

        public Long getAlimentoId() {
            return alimentoId;
        }

        public void setAlimentoId(Long alimentoId) {
            this.alimentoId = alimentoId;
        }

        public Double getQuantidadeEmGramas() {
            return quantidadeEmGramas;
        }

        public void setQuantidadeEmGramas(Double quantidadeEmGramas) {
            this.quantidadeEmGramas = quantidadeEmGramas;
        }
    }
}