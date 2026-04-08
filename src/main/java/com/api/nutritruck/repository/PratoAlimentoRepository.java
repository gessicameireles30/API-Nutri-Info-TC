package com.api.nutritruck.repository;

import com.api.nutritruck.model.PratoAlimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PratoAlimentoRepository extends JpaRepository<PratoAlimento, Long> {

    List<PratoAlimento> findByPratoId(Long pratoId);
}