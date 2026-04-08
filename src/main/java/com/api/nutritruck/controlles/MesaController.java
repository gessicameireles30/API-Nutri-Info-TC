package com.api.nutritruck.controlles;

import com.api.nutritruck.model.Mesa;
import com.api.nutritruck.model.StatusMesa;
import com.api.nutritruck.service.MesaService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mesas")
@CrossOrigin(origins = "*")
public class MesaController {

    private final MesaService mesaService;

    public MesaController(MesaService mesaService) {
        this.mesaService = mesaService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Mesa criarMesa(@RequestBody Mesa mesa, Authentication auth) {

        System.out.println("🔥 CONTROLLER ALCANÇADO");
        System.out.println("AUTH: " + auth);
        System.out.println("AUTHORITIES: " + auth.getAuthorities());

        return mesaService.salvar(mesa);
    }
    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public List<Mesa> listar() {
        return mesaService.listarTodas();
    }


    @GetMapping("/qr/{codigoQr}")
    public Mesa validarMesaPorQr(@PathVariable String codigoQr) {
        return mesaService.validarQrCode(codigoQr);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/liberar")
    public Mesa liberarMesa(@PathVariable Long id) {
        return mesaService.liberarMesa(id);
    }


    @GetMapping("/status/{status}")
    public List<Mesa> listarPorStatus(@PathVariable StatusMesa status) {
        return mesaService.listarPorStatus(status);
    }
}