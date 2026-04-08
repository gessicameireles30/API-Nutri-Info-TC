package com.api.nutritruck.repository;

import com.api.nutritruck.model.Prato;
import com.api.nutritruck.model.RestricaoAlimentar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PratoRepository extends JpaRepository<Prato, Long> {

    @Query("SELECT p FROM Prato p WHERE p.restricaoAlimentar = :restricao")
    List<Prato> filtrarPorRestricao(@Param("restricao") RestricaoAlimentar restricao);


    @Query("""
SELECT DISTINCT p FROM Prato p
JOIN p.pratoAlimentos pa
JOIN pa.alimento a
WHERE 
(:restricao = 'SEM_GLUTEN' AND a.nome NOT LIKE '%trigo%')
OR (:restricao = 'SEM_LACTOSE' AND a.nome NOT LIKE '%leite%')
OR (:restricao = 'VEGANO' AND a.nome NOT LIKE '%carne%' AND a.nome NOT LIKE '%leite%' AND a.nome NOT LIKE '%ovo%')
OR (:restricao = 'LOW_SODIUM' AND a.sodio100g < 120)
""")
    List<Prato> filtrarPorRestricao(@Param("restricao") String restricao);




}