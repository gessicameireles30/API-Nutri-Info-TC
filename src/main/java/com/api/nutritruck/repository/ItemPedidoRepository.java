package com.api.nutritruck.repository;

import com.api.nutritruck.model.ItemPedido;
import com.api.nutritruck.model.Pedido;
import com.api.nutritruck.model.Prato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {

    List<ItemPedido> findByPedidoId(Long pedidoId);

    Optional<ItemPedido> findByPedidoAndPrato(Pedido pedido, Prato prato);
}
