package com.api.nutritruck.repository;

import com.api.nutritruck.model.Alimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlimentoRepository extends JpaRepository<Alimento, Long> {


    List<Alimento> findByNomeContainingIgnoreCase(String nome);

    @Query("""
        SELECT a FROM Alimento a 
        WHERE a.gorduras100g <= :maxGordura
    """)
    List<Alimento> filtrarPorGordura(Double maxGordura);


    @Query("""
        SELECT a FROM Alimento a 
        WHERE a.proteinas100g >= :minProteina
    """)
    List<Alimento> filtrarPorProteina(Double minProteina);
}