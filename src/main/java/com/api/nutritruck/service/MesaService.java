package com.api.nutritruck.service;

import com.api.nutritruck.exception.BusinessRuleException;
import com.api.nutritruck.exception.ResourceNotFoundException;
import com.api.nutritruck.model.Mesa;
import com.api.nutritruck.model.StatusMesa;
import com.api.nutritruck.repository.MesaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MesaService {

    private final MesaRepository mesaRepository;

    public MesaService(MesaRepository mesaRepository) {
        this.mesaRepository = mesaRepository;
    }

    public List<Mesa> listarTodas() {
        return mesaRepository.findAll();
    }

    public Mesa buscarPorId(Long id) {
        return mesaRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Mesa", id)
                );
    }

    public Mesa salvar(Mesa mesa) {
        mesa.setStatus(StatusMesa.DISPONIVEL);
        return mesaRepository.save(mesa);
    }

    // 🔎 Apenas valida QR
    public Mesa validarQrCode(String codigoQr) {
        return mesaRepository.findByCodigoQr(codigoQr)
                .orElseThrow(() ->
                        new ResourceNotFoundException("QR Code inválido.")
                );
    }

    // 🔐 Ocupação via QR Code
    @Transactional
    public Mesa ocuparMesaPorQrCode(String codigoQr) {

        Mesa mesa = validarQrCode(codigoQr);

        if (mesa.getStatus() == StatusMesa.OCUPADA) {
            throw new BusinessRuleException("Mesa já está ocupada.");
        }

        mesa.setStatus(StatusMesa.OCUPADA);

        return mesaRepository.save(mesa);
    }

    // 💳 Liberação após pagamento
    @Transactional
    public Mesa liberarMesa(Long id) {

        Mesa mesa = buscarPorId(id);

        if (mesa.getStatus() == StatusMesa.DISPONIVEL) {
            throw new BusinessRuleException("Mesa já está disponível.");
        }

        mesa.setStatus(StatusMesa.DISPONIVEL);

        return mesaRepository.save(mesa);
    }

    public List<Mesa> listarPorStatus(StatusMesa status) {
        return mesaRepository.findByStatus(status);
    }
}