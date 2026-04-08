package com.api.nutritruck.service;

import com.api.nutritruck.exception.BusinessRuleException;
import com.api.nutritruck.exception.ResourceNotFoundException;
import com.api.nutritruck.model.StatusPedido;
import com.api.nutritruck.model.*;
import com.api.nutritruck.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final MesaRepository mesaRepository;

    public PedidoService(PedidoRepository pedidoRepository,
                         MesaRepository mesaRepository) {
        this.pedidoRepository = pedidoRepository;
        this.mesaRepository = mesaRepository;
    }

    public Pedido criarPedido(Cliente cliente, Integer numeroMesa) {

        if (numeroMesa == null) {
            throw new BusinessRuleException("Leitura do QR Code obrigatória.");
        }

        Mesa mesa = mesaRepository.findByNumeroMesa(numeroMesa)
                .orElseThrow(() -> new ResourceNotFoundException("Mesa", numeroMesa));



        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setMesa(mesa);
        pedido.setStatus(StatusPedido.ABERTO);

        return pedidoRepository.save(pedido);
    }


    public Pedido buscarPedidoAberto(Cliente cliente) {
        Pedido pedido = pedidoRepository
                .findByClienteAndStatus(cliente, StatusPedido.ABERTO)
                .orElseThrow(() ->
                        new RuntimeException("Leia o QR Code antes de pedir.")
                );

        // Força carregamento
        pedido.getMesa().getNumeroMesa();
        pedido.getCliente().getNome();
        if (pedido.getItens() != null) {
            pedido.getItens().forEach(item -> item.getPrato().getNome());
        }

        return pedido;
    }

    // 🔹 Novo método para salvar alterações no pedido
    public Pedido salvar(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

}