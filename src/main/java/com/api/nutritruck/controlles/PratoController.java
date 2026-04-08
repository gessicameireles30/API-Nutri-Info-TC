package com.api.nutritruck.controlles;

import com.api.nutritruck.dto.InformacaoNutricionalDTO;
import com.api.nutritruck.dto.PratoDTO;
import com.api.nutritruck.model.Prato;
import com.api.nutritruck.model.PratoAlimento;
import com.api.nutritruck.repository.PratoAlimentoRepository;
import com.api.nutritruck.service.CalculoNutricionalService;
import com.api.nutritruck.service.PratoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/pratos")
public class PratoController {

    @Autowired
    private PratoService pratoService;

    @Autowired
    private PratoAlimentoRepository pratoAlimentoRepository;

    @Autowired
    private CalculoNutricionalService calculoService;

    @GetMapping
    public ResponseEntity<List<Prato>> listar() {
        return ResponseEntity.ok(pratoService.listarTodos());
    }


    @GetMapping("/dto")
    public ResponseEntity<List<PratoDTO>> listarDTO() {
        return ResponseEntity.ok(pratoService.listarTodosDTO());
    }


    @GetMapping("/{id}")
    public ResponseEntity<PratoDTO> buscarPorId(@PathVariable Long id) {
        Prato prato = pratoService.buscarPorId(id);
        return ResponseEntity.ok(PratoDTO.from(prato, null));
    }


    @GetMapping("/{id}/nutricao")
    public ResponseEntity<InformacaoNutricionalDTO> obterNutricao(@PathVariable Long id) {

        List<PratoAlimento> ingredientes = pratoAlimentoRepository.findByPratoId(id);

        return ResponseEntity.ok(calculoService.calcular(ingredientes));
    }


    @GetMapping("/restricao/{tipo}")
    public ResponseEntity<List<PratoDTO>> filtrarPorRestricao(@PathVariable String tipo) {
        return ResponseEntity.ok(pratoService.filtrarPorRestricao(tipo));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Prato> criar(@RequestBody Prato prato) {
        return ResponseEntity.ok(pratoService.salvar(prato));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Prato> atualizar(@PathVariable Long id, @RequestBody Prato prato) {
        return ResponseEntity.ok(pratoService.atualizar(id, prato));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        pratoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}