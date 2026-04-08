package com.api.nutritruck.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "cliente")
public class Cliente extends Usuario {

    @Column(unique = true, length = 11)
    private String cpf;

    @Column(unique = true, updatable = false)
    private String googleId;

    @Column(nullable = false)
    private boolean primeiroAcesso = true;


    @Column(nullable = false)
    private boolean ativo = true;

    @Embedded
    private Endereco endereco;

    @OneToMany(mappedBy = "cliente", fetch = FetchType.LAZY)
    private List<Pedido> pedidos;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Reserva> reservas;

    public Cliente() {}

    public Cliente(String nome, String email, String googleId) {
        super(null, nome, email, null, null, Role.CLIENTE);
        this.googleId = googleId;
    }

    public Cliente(Long idPessoa, String nome, String email, String senha,
                   String telefone, Role role, Endereco endereco,
                   String cpf, String googleId) {

        super(idPessoa, nome, email, senha, telefone, role);
        this.endereco = endereco;
        this.cpf = cpf;
        this.googleId = googleId;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getGoogleId() {
        return googleId;
    }

    public void setGoogleId(String googleId) {
        this.googleId = googleId;
    }

    public boolean isPrimeiroAcesso() {
        return primeiroAcesso;
    }

    public void setPrimeiroAcesso(boolean primeiroAcesso) {
        this.primeiroAcesso = primeiroAcesso;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}