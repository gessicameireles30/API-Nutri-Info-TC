package com.api.nutritruck.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "prato_alimento")
public class PratoAlimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "prato_id")
    @JsonBackReference
    private Prato prato;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "alimento_id", nullable = false)
    private Alimento alimento;

    @JsonProperty("quantidadeEmGramas")
    @Column(name = "quantidade_gramas", nullable = false)
    private Double quantidadeGramas;


    // getters e setters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Prato getPrato() {
        return prato;
    }

    public void setPrato(Prato prato) {
        this.prato = prato;
    }

    public Alimento getAlimento() {
        return alimento;
    }

    public void setAlimento(Alimento alimento) {
        this.alimento = alimento;
    }

    public Double getQuantidadeGramas() {
        return quantidadeGramas;
    }

    public void setQuantidadeGramas(Double quantidadeGramas) {
        this.quantidadeGramas = quantidadeGramas;
    }
}