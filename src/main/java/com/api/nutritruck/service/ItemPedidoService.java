package com.api.nutritruck.service;

import com.api.nutritruck.dto.ItemPedidoDTO;
import com.api.nutritruck.model.Cliente;
import com.api.nutritruck.model.ItemPedido;
import com.api.nutritruck.model.Pedido;
import com.api.nutritruck.model.Prato;
import com.api.nutritruck.repository.ItemPedidoRepository;
import com.api.nutritruck.repository.PratoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class ItemPedidoService {

    private final ItemPedidoRepository itemPedidoRepository;
    private final PedidoService pedidoService;
    private final PratoRepository pratoRepository; // ✅ declare aqui

    public ItemPedidoService(ItemPedidoRepository itemPedidoRepository,
                             PedidoService pedidoService,
                             PratoRepository pratoRepository) {
        this.itemPedidoRepository = itemPedidoRepository;
        this.pedidoService = pedidoService;
        this.pratoRepository = pratoRepository;

    }

    public void adicionarItem(Cliente cliente, ItemPedidoDTO itemDTO) {

        Pedido pedidoAberto = pedidoService.buscarPedidoAberto(cliente);

        Prato prato = pratoRepository.findById(itemDTO.pratoId())
                .orElseThrow(() -> new RuntimeException("Prato não encontrado"));

        // 🔥 Verifica se já existe o prato no pedido
        Optional<ItemPedido> itemExistente = pedidoAberto.getItens()
                .stream()
                .filter(i -> i.getPrato().getId().equals(prato.getId()))
                .findFirst();

        if (itemExistente.isPresent()) {

            // 🔥 só aumenta quantidade
            ItemPedido item = itemExistente.get();
            item.setQuantidade(item.getQuantidade() + itemDTO.quantidade());

            itemPedidoRepository.save(item);

        } else {

            // 🔥 cria novo
            ItemPedido novoItem = new ItemPedido();
            novoItem.setPedido(pedidoAberto);
            novoItem.setPrato(prato);
            novoItem.setQuantidade(itemDTO.quantidade());
            novoItem.setPrecoUnitario(
                    BigDecimal.valueOf(prato.getPreco())
            );

            itemPedidoRepository.save(novoItem);
        }
    }


    public void removerItem(Cliente cliente, Long itemId) {

        Pedido pedidoAberto = pedidoService.buscarPedidoAberto(cliente);

        // Busca o item na lista do pedido
        ItemPedido item = pedidoAberto.getItens()
                .stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Item não encontrado"));

        // Remove da lista → orphanRemoval = true remove do banco
        pedidoAberto.getItens().remove(item);

        // Salva o pedido
        pedidoService.salvar(pedidoAberto);
    }



}