package com.api.nutritruck.repository;

import com.api.nutritruck.model.Cliente;
import com.api.nutritruck.model.Mesa;
import com.api.nutritruck.model.Reserva;
import com.api.nutritruck.model.StatusReserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    boolean existsByMesaAndDataReserva(Mesa mesa, LocalDate dataReserva);

    boolean existsByMesaAndDataReservaAndIdNot(
            Mesa mesa,
            LocalDate dataReserva,
            Long id
    );

    List<Reserva> findByDataReserva(LocalDate dataReserva);

    Optional<Reserva> findByMesa_NumeroMesa(Integer numeroMesa);

    int countByClienteAndStatus(Cliente cliente, StatusReserva status);

    int countByDataReservaAndStatus(LocalDate dataReserva, StatusReserva status);
}