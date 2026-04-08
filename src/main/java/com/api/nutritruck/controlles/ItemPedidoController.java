package com.api.nutritruck.controlles;

import com.api.nutritruck.dto.ItemPedidoDTO;
import com.api.nutritruck.model.Cliente;
import com.api.nutritruck.model.ItemPedido;
import com.api.nutritruck.service.ClienteService;
import com.api.nutritruck.service.ItemPedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/pedido/item")
public class ItemPedidoController {

    private final ItemPedidoService itemPedidoService;
    private final ClienteService clienteService;

    public ItemPedidoController(ItemPedidoService itemPedidoService,
                                ClienteService clienteService) {
        this.itemPedidoService = itemPedidoService;
        this.clienteService = clienteService;
    }

    @PostMapping
    public ResponseEntity<?> adicionarItem(
            @RequestBody ItemPedidoDTO itemDTO,
            Authentication auth) {

        // 1️⃣ pega o cliente logado
        Cliente cliente = clienteService.buscarPorEmail(auth.getName());

        // 2️⃣ adiciona item via service
        itemPedidoService.adicionarItem(cliente, itemDTO);

        return ResponseEntity.ok(Map.of("mensagem", "Item adicionado com sucesso"));

    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<?> removerItem(
            @PathVariable Long itemId,
            Authentication auth) {

        Cliente cliente = clienteService.buscarPorEmail(auth.getName());

        itemPedidoService.removerItem(cliente, itemId);

        return ResponseEntity.ok(Map.of("mensagem", "Item removido com sucesso"));
    }



}