package com.api.nutritruck.controlles;

import com.api.nutritruck.dto.PedidoDTO;
import com.api.nutritruck.exception.BusinessRuleException;
import com.api.nutritruck.model.Cliente;
import com.api.nutritruck.model.Pedido;
import com.api.nutritruck.service.ClienteService;
import com.api.nutritruck.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/pedido")
public class PedidoController {

    private final PedidoService pedidoService;
    private final ClienteService clienteService;

    public PedidoController(PedidoService pedidoService,
                            ClienteService clienteService) {
        this.pedidoService = pedidoService;
        this.clienteService = clienteService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('CLIENTE','FUNCIONARIO')")
    public ResponseEntity<Pedido> criarPedido(
            @RequestParam Integer numeroMesa,
            Principal principal) {

        if (numeroMesa == null) {
            throw new BusinessRuleException("Leitura do QR Code obrigatória.");
        }

        Cliente cliente = clienteService.buscarPorEmail(principal.getName());

        return ResponseEntity.ok(
                pedidoService.criarPedido(cliente, numeroMesa)
        );
    }

    @GetMapping("/aberto")
    @PreAuthorize("hasRole('CLIENTE')")
    public ResponseEntity<PedidoDTO> getPedidoAberto(Authentication auth) {
        Cliente cliente = clienteService.buscarPorEmail(auth.getName());
        Pedido pedido = pedidoService.buscarPedidoAberto(cliente);
        return ResponseEntity.ok(PedidoDTO.from(pedido));
    }

    @PreAuthorize("hasAuthority('FUNCIONARIO')")
    @GetMapping("/todos")
    public ResponseEntity<List<Pedido>> listarTodos() {
        return ResponseEntity.ok(pedidoService.listarTodos());

    }



}