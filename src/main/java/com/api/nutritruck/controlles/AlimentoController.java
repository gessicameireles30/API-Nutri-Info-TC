package com.api.nutritruck.controlles;

import com.api.nutritruck.model.Alimento;
import com.api.nutritruck.service.AlimentoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alimentos")
@CrossOrigin(origins = "*")
public class AlimentoController {

    private final AlimentoService alimentoService;

    public AlimentoController(AlimentoService alimentoService) {
        this.alimentoService = alimentoService;
    }

    @GetMapping
    public List<Alimento> listar() {
        return alimentoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Alimento buscar(@PathVariable Long id) {
        return alimentoService.buscarPorId(id);
    }

    @PostMapping
    public Alimento criar(@RequestBody Alimento alimento) {
        return alimentoService.salvar(alimento);
    }

    @PutMapping("/{id}")
    public Alimento atualizar(@PathVariable Long id, @RequestBody Alimento alimento) {
        return alimentoService.atualizar(id, alimento);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        alimentoService.deletar(id);
    }


    @GetMapping("/filtro/gordura")
    public List<Alimento> filtrarPorGordura(@RequestParam Double max) {
        return alimentoService.filtrarPorGordura(max);
    }


    @GetMapping("/filtro/proteina")
    public List<Alimento> filtrarPorProteina(@RequestParam Double min) {
        return alimentoService.filtrarPorProteina(min);
    }
}