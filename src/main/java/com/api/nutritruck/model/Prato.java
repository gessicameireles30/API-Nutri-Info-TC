package com.api.nutritruck.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Prato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private Double preco;

    @Enumerated(EnumType.STRING)
    @Column(name = "restricao_alimentar")
    private RestricaoAlimentar restricaoAlimentar;

    @Enumerated(EnumType.STRING)
    @Column(name = "categoria_prato")
    private CategoriaPrato categoriaPrato;

    @OneToMany(mappedBy = "prato", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<PratoAlimento> pratoAlimentos = new ArrayList<>();

    // Getters e setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public RestricaoAlimentar getRestricaoAlimentar() {
        return restricaoAlimentar;
    }

    public void setRestricaoAlimentar(RestricaoAlimentar restricaoAlimentar) {
        this.restricaoAlimentar = restricaoAlimentar;
    }

    public CategoriaPrato getCategoriaPrato() {
        return categoriaPrato;
    }

    public void setCategoriaPrato(CategoriaPrato categoriaPrato) {
        this.categoriaPrato = categoriaPrato;
    }

    public List<PratoAlimento> getPratoAlimentos() {
        return pratoAlimentos;
    }

    public void setPratoAlimentos(List<PratoAlimento> pratoAlimentos) {
        this.pratoAlimentos = pratoAlimentos;
    }
}