package com.api.nutritruck.dto;

public class InformacaoNutricionalDTO {

    private Double calorias;
    private Double carboidratos;
    private Double proteinas;
    private Double gorduras;
    private Double fibras;
    private Double sodio;

    public Double getCalorias() {
        return calorias;
    }

    public void setCalorias(Double calorias) {
        this.calorias = calorias;
    }

    public Double getCarboidratos() {
        return carboidratos;
    }

    public void setCarboidratos(Double carboidratos) {
        this.carboidratos = carboidratos;
    }

    public Double getProteinas() {
        return proteinas;
    }

    public void setProteinas(Double proteinas) {
        this.proteinas = proteinas;
    }

    public Double getGorduras() {
        return gorduras;
    }

    public void setGorduras(Double gorduras) {
        this.gorduras = gorduras;
    }

    public Double getFibras() {
        return fibras;
    }

    public void setFibras(Double fibras) {
        this.fibras = fibras;
    }

    public Double getSodio() {
        return sodio;
    }

    public void setSodio(Double sodio) {
        this.sodio = sodio;
    }
}