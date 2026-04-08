package com.api.nutritruck.dto;

import com.api.nutritruck.model.PratoAlimento;

public class PratoAlimentoDTO {

    private Long id;
    private Long pratoId;
    private Long alimentoId;
    private String nomeAlimento;
    private Double quantidadeGramas;

    public PratoAlimentoDTO() {}

    public PratoAlimentoDTO(PratoAlimento pa) {
        this.id = pa.getId();

        if (pa.getPrato() != null) {
            this.pratoId = pa.getPrato().getId();
        }

        if (pa.getAlimento() != null) {
            this.alimentoId = pa.getAlimento().getId();
            this.nomeAlimento = pa.getAlimento().getNome();
        }

        this.quantidadeGramas = Double.valueOf(pa.getQuantidadeGramas());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPratoId() {
        return pratoId;
    }

    public void setPratoId(Long pratoId) {
        this.pratoId = pratoId;
    }

    public Long getAlimentoId() {
        return alimentoId;
    }

    public void setAlimentoId(Long alimentoId) {
        this.alimentoId = alimentoId;
    }

    public String getNomeAlimento() {
        return nomeAlimento;
    }

    public void setNomeAlimento(String nomeAlimento) {
        this.nomeAlimento = nomeAlimento;
    }

    public Double getQuantidadeGramas() {
        return quantidadeGramas;
    }

    public void setQuantidadeGramas(Double quantidadeGramas) {
        this.quantidadeGramas = quantidadeGramas;
    }
}