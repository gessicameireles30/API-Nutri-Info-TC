package com.api.nutritruck.dto;


import com.api.nutritruck.model.CategoriaPrato;
import com.api.nutritruck.model.Prato;




import java.util.List;


public record PratoDTO(
        Long id,
        String nome,
        Double preco,
        CategoriaPrato categoriaPrato,
        String restricaoAlimentar,
        List<AlimentoDTO> alimentos






) {


    public static PratoDTO from(Prato prato, List<AlimentoDTO> alimentosDTO) {
        return new PratoDTO(
                prato.getId(),
                prato.getNome(),
                prato.getPreco(),
                prato.getCategoriaPrato(),
                prato.getRestricaoAlimentar() != null
                        ? prato.getRestricaoAlimentar().name()
                        : "SEM_RESTRICAO",
                alimentosDTO




        );
    }




}
