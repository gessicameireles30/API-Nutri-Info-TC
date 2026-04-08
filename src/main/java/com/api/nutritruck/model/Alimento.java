package com.api.nutritruck.model;

import jakarta.persistence.*;

@Entity
@Table(name = "alimento")
public class Alimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    // ===== VALORES NUTRICIONAIS (por 100g) =====

    @Column(nullable = false)
    private Double calorias100g;

    @Column(nullable = false)
    private Double carboidratos100g;

    @Column(nullable = false)
    private Double proteinas100g;

    @Column(nullable = false)
    private Double gorduras100g;

    @Column(nullable = false)
    private Double fibras100g;

    @Column(nullable = false)
    private Double sodio100g;

    // ===== RESTRIÇÕES ALIMENTARES =====

    @Column(nullable = true)
    private Boolean contemGluten;

    @Column(nullable = false)
    private Boolean contemLactose = false;

    @Column(nullable = false)
    private boolean contemAcucar;

    @Column(nullable = false)
    private Boolean origemAnimal = false;

    public Alimento() {}

    // ===== GETTERS E SETTERS =====

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getCalorias100g() {
        return calorias100g;
    }

    public void setCalorias100g(Double calorias100g) {
        this.calorias100g = calorias100g;
    }

    public Double getCarboidratos100g() {
        return carboidratos100g;
    }

    public void setCarboidratos100g(Double carboidratos100g) {
        this.carboidratos100g = carboidratos100g;
    }

    public Double getProteinas100g() {
        return proteinas100g;
    }

    public void setProteinas100g(Double proteinas100g) {
        this.proteinas100g = proteinas100g;
    }

    public Double getGorduras100g() {
        return gorduras100g;
    }

    public void setGorduras100g(Double gorduras100g) {
        this.gorduras100g = gorduras100g;
    }

    public Double getFibras100g() {
        return fibras100g;
    }

    public void setFibras100g(Double fibras100g) {
        this.fibras100g = fibras100g;
    }

    public Double getSodio100g() {
        return sodio100g;
    }

    public void setSodio100g(Double sodio100g) {
        this.sodio100g = sodio100g;
    }

    public Boolean getContemGluten() {
        return contemGluten;
    }

    public void setContemGluten(Boolean contemGluten) {
        this.contemGluten = contemGluten;
    }

    public Boolean getContemLactose() {
        return contemLactose;
    }

    public void setContemLactose(Boolean contemLactose) {
        this.contemLactose = contemLactose;
    }

    public Boolean getContemAcucar() {
        return contemAcucar;
    }

    public void setContemAcucar(Boolean contemAcucar) {
        this.contemAcucar = contemAcucar;
    }

    public Boolean getOrigemAnimal() {
        return origemAnimal;
    }

    public void setOrigemAnimal(Boolean origemAnimal) {
        this.origemAnimal = origemAnimal;
    }
}