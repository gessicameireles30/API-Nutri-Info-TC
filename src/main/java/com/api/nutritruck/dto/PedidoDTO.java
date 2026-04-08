package com.api.nutritruck.dto;

import com.api.nutritruck.model.ItemPedido;
import com.api.nutritruck.model.Pedido;

import java.util.List;

public record PedidoDTO(
        Long id,
        String status,
        String observacoes,
        ClienteDTO cliente,
        MesaDTO mesa,
        List<ItemPedidoDTO> itens
) {

    public static PedidoDTO from(Pedido pedido) {
        return new PedidoDTO(
                pedido.getId(),
                pedido.getStatus().name(),
                pedido.getObservacoes(),
                ClienteDTO.from(pedido.getCliente()),
                MesaDTO.from(pedido.getMesa()),
                pedido.getItens().stream().map(ItemPedidoDTO::from).toList()
        );
    }
}