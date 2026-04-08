package com.api.nutritruck.controlles;

import com.api.nutritruck.dto.PratoNutricionalDTO;
import com.api.nutritruck.service.PratoNutricionalService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pratos/nutricional")
public class PratoNutricionalController {

    private final PratoNutricionalService service;

    public PratoNutricionalController(PratoNutricionalService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public PratoNutricionalDTO calcular(@PathVariable Long id) {
        return service.calcular(id);
    }
}