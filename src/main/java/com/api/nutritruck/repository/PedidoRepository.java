package com.api.nutritruck.repository;

import com.api.nutritruck.model.Cliente;
import com.api.nutritruck.model.Pedido;
import com.api.nutritruck.model.StatusPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    boolean existsByClienteAndStatus(Cliente cliente, StatusPedido status);

    Optional<Pedido> findByClienteAndStatus(
            Cliente cliente,
            StatusPedido status
    );
}