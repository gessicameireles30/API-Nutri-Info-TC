package com.api.nutritruck.repository;

import com.api.nutritruck.model.Mesa;
import com.api.nutritruck.model.StatusMesa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MesaRepository extends JpaRepository<Mesa, Long> {

    List<Mesa> findByStatus(StatusMesa status);

    Optional<Mesa> findByCodigoQr(String codigoQr);

    @Query("""
        SELECT m FROM Mesa m
        WHERE m.idMesa NOT IN (
            SELECT r.mesa.idMesa FROM Reserva r
            WHERE r.dataReserva = :data
        )
    """)
    List<Mesa> findMesasDisponiveisPorData(LocalDate data);


    Optional<Mesa> findByNumeroMesa(Integer numero);


}