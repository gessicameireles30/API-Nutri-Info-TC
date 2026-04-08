package com.api.nutritruck.controlles;

import com.api.nutritruck.dto.ReservaDTO;
import com.api.nutritruck.model.Cliente;
import com.api.nutritruck.model.Reserva;
import com.api.nutritruck.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    // Criar reserva
    @PostMapping("/{mesaId}")
    public ResponseEntity<?> criarReserva(
            @PathVariable Long mesaId,
            @Valid @RequestBody Reserva reserva,
            Authentication authentication
    ) {
        try {
            // ✅ forma correta
            String email = authentication.getName();

            Cliente cliente = reservaService.buscarClientePorEmail(email);

            Reserva reservaCriada =
                    reservaService.criarReserva(cliente.getIdUsuario(), mesaId, reserva);

            return ResponseEntity.ok(reservaCriada);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @GetMapping
    public ResponseEntity<List<ReservaDTO>> listarReservas() {
        return ResponseEntity.ok(reservaService.listarReservas());
    }


    // Cancelar reserva
    @PutMapping("/cancelar/{reservaId}")
    public ResponseEntity<?> cancelarReserva(@PathVariable Long reservaId) {
        try {
            Reserva reservaCancelada = reservaService.cancelarReserva(reservaId);
            return ResponseEntity.ok(reservaCancelada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
