package com.api.nutritruck.service;

import com.api.nutritruck.dto.ReservaDTO;
import com.api.nutritruck.model.*;
import com.api.nutritruck.repository.ClienteRepository;
import com.api.nutritruck.repository.MesaRepository;
import com.api.nutritruck.repository.ReservaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final ClienteRepository clienteRepository;
    private final MesaRepository mesaRepository;

    public ReservaService(ReservaRepository reservaRepository,
                          ClienteRepository clienteRepository,
                          MesaRepository mesaRepository) {
        this.reservaRepository = reservaRepository;
        this.clienteRepository = clienteRepository;
        this.mesaRepository = mesaRepository;
    }

    @Transactional
    public Reserva criarReserva(Long clienteId, Long mesaId, Reserva reserva) {


        System.out.println("=== Tentando criar reserva ===");
        System.out.println("Cliente ID recebido: " + clienteId);
        System.out.println("Mesa ID recebida: " + mesaId);
        System.out.println("Reserva recebida: " + reserva);


        // ✅ Validar cliente
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        System.out.println("Cliente encontrado: " + cliente.getNome());


        // ✅ Validar mesa
        Mesa mesa = mesaRepository.findById(mesaId)
                .orElseThrow(() -> new RuntimeException("Mesa não encontrada"));
        System.out.println("Mesa encontrada.");


        // ✅ Checar limite de reservas ativas
        int reservasAtivas = reservaRepository.countByClienteAndStatus(cliente, StatusReserva.ATIVA);
        System.out.println("Reservas ativas do cliente: " + reservasAtivas);
        if (reservasAtivas >= 3) {
            throw new RuntimeException("Cliente já possui 3 reservas ativas.");
        }


        // ✅ Checar se a mesa já está reservada para a data
        if (reserva.getDataReserva() == null) {
            throw new RuntimeException("Data da reserva não pode ser nula.");
        }
        boolean mesaJaReservada = reservaRepository.existsByMesaAndDataReserva(mesa, reserva.getDataReserva());
        System.out.println("Mesa já reservada para a data? " + mesaJaReservada);
        if (mesaJaReservada) {
            throw new RuntimeException("Mesa já reservada para esta data.");
        }






        // ✅ Preencher dados obrigatórios
        reserva.setNomeCliente(cliente.getNome());
        reserva.setCliente(cliente);
        reserva.setMesa(mesa);
        reserva.setStatus(StatusReserva.ATIVA);


        Reserva reservaSalva = reservaRepository.save(reserva);
        System.out.println("Reserva criada com sucesso! ID: " + reservaSalva.getId());


        return reservaSalva;
    }


    @Transactional(readOnly = true)
    public Cliente buscarClientePorEmail(String email) {
        return clienteRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));




    }

    @Transactional(readOnly = true)
    public List<ReservaDTO> listarReservas() {
        return reservaRepository.findAll()
                .stream()
                .map(ReservaDTO::from)
                .toList();
    }


    @Transactional
    public Reserva cancelarReserva(Long id) {

        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva não encontrada"));

        reserva.setStatus(StatusReserva.CANCELADA);
        return reservaRepository.save(reserva);
    }
}
