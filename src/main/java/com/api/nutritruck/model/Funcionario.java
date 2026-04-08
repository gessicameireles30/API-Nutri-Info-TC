package com.api.nutritruck.model;

import jakarta.persistence.*;

@Entity
@Table(name = "funcionario")
public class Funcionario extends Usuario {

    @Column(nullable = false)
    private String funcao;

    public Funcionario() {}

    public Funcionario(Long idPessoa,
                       String nome,
                       String email,
                       String senha,
                       String telefone,
                       String funcao) {

        super(idPessoa, nome, email, senha, telefone, Role.FUNCIONARIO);
        this.funcao = funcao;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }
}