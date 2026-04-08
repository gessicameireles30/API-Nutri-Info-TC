package com.api.nutritruck.controlles;

import com.api.nutritruck.dto.AlimentoDTO;
import com.api.nutritruck.dto.InformacaoNutricionalDTO;
import com.api.nutritruck.dto.PratoDTO;
import com.api.nutritruck.model.Prato;
import com.api.nutritruck.model.PratoAlimento;
import com.api.nutritruck.model.RestricaoAlimentar;
import com.api.nutritruck.repository.PratoAlimentoRepository;
import com.api.nutritruck.repository.PratoRepository;
import com.api.nutritruck.service.CalculoNutricionalService;
import com.api.nutritruck.service.RestricaoAlimentarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/pratos/restricoes")
public class RestricaoAlimentarController {

    @Autowired
    private PratoRepository pratoRepository;

    @Autowired
    private PratoAlimentoRepository pratoAlimentoRepository;

    @Autowired
    private CalculoNutricionalService calculoService;

    @Autowired
    private RestricaoAlimentarService restricaoService;

    @GetMapping
    public List<PratoDTO> listarComRestricoes(
            @RequestParam(required = false) List<RestricaoAlimentar> restricoes) {

        List<Prato> pratos = pratoRepository.findAll();
        List<PratoDTO> resultado = new ArrayList<>();

        for (Prato prato : pratos) {

            List<PratoAlimento> ingredientes =
                    pratoAlimentoRepository.findByPratoId(prato.getId());

            InformacaoNutricionalDTO nutricao =
                    calculoService.calcular(ingredientes);

            if (restricoes == null || restricaoService
                    .atendeRestricoes(ingredientes, restricoes, nutricao)) {

                resultado.add(PratoDTO.from(prato, (List<AlimentoDTO>) nutricao));
            }
        }

        return resultado;
    }
}