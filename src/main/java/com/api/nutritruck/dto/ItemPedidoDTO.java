package com.api.nutritruck.dto;

import com.api.nutritruck.model.ItemPedido;

public record ItemPedidoDTO(
        Long id,
        Long pratoId,
        String nomePrato,
        Integer quantidade,
        java.math.BigDecimal precoUnitario
) {
    public static ItemPedidoDTO from(ItemPedido item) {
        return new ItemPedidoDTO(
                item.getId(),
                item.getPrato().getId(),
                item.getPrato().getNome(),
                item.getQuantidade(),
                item.getPrecoUnitario()
        );
    }
}