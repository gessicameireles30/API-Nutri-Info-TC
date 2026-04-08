package com.api.nutritruck.model;

import com.api.nutritruck.model.StatusMesa;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "mesa")
public class Mesa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mesa")
    private Long idMesa;

    @Column(name = "numero_mesa", nullable = false, unique = true)
    private Integer numeroMesa;

    // QR Code da mesa
    @Column(name = "codigo_qr", nullable = false, unique = true)
    private String codigoQr;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusMesa status;

    @Column(name = "quantidade_pessoas", nullable = false)
    private Integer quantidadePessoas;

    @OneToMany(mappedBy = "mesa", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Reserva> reservas;

    public Mesa() {}

    // ⚠️ NÃO inclua id no construtor quando é IDENTITY
    public Mesa(Integer numeroMesa, String codigoQr,
                StatusMesa status, Integer quantidadePessoas) {
        this.numeroMesa = numeroMesa;
        this.codigoQr = codigoQr;
        this.status = status;
        this.quantidadePessoas = quantidadePessoas;
    }

    public Long getIdMesa() {
        return idMesa;
    }

    public Integer getNumeroMesa() {
        return numeroMesa;
    }

    public void setNumeroMesa(Integer numeroMesa) {
        this.numeroMesa = numeroMesa;
    }

    public String getCodigoQr() {
        return codigoQr;
    }

    public void setCodigoQr(String codigoQr) {
        this.codigoQr = codigoQr;
    }

    public StatusMesa getStatus() {
        return status;
    }

    public void setStatus(StatusMesa status) {
        this.status = status;
    }

    public Integer getQuantidadePessoas() {
        return quantidadePessoas;
    }

    public void setQuantidadePessoas(Integer quantidadePessoas) {
        this.quantidadePessoas = quantidadePessoas;
    }
}