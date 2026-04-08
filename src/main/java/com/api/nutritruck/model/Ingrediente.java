package com.api.nutritruck.model;

import jakarta.persistence.*;

@Entity
public class Ingrediente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;


    private Double calorias100g;
    private Double sodio100g;


    private Boolean contemGluten;
    private Boolean contemLactose;
    private Boolean contemAcucar;
    private Boolean origemAnimal;

    public Ingrediente() {}

    public Ingrediente(Long id, String nome, Double calorias100g, Double sodio100g,
                       Boolean contemGluten, Boolean contemAcucar, Boolean contemLactose, Boolean origemAnimal) {
        this.id = id;
        this.nome = nome;
        this.calorias100g = calorias100g;
        this.sodio100g = sodio100g;
        this.contemGluten = contemGluten;
        this.contemAcucar = contemAcucar;
        this.contemLactose = contemLactose;
        this.origemAnimal = origemAnimal;
    }

    // getters e setters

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

    public Double getCalorias100g() {
        return calorias100g;
    }

    public void setCalorias100g(Double calorias100g) {
        this.calorias100g = calorias100g;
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