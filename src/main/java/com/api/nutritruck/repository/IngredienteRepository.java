package com.api.nutritruck.repository;

import com.api.nutritruck.model.Ingrediente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IngredienteRepository extends JpaRepository<Ingrediente, Long> {

    // Ingredientes SEM gluten
    List<Ingrediente> findByContemGlutenFalse();

    // Ingredientes SEM lactose
    List<Ingrediente> findByContemLactoseFalse();

    // Ingredientes SEM açúcar
    List<Ingrediente> findByContemAcucarFalse();

    // Ingredientes VEGANOS (sem origem animal)
    List<Ingrediente> findByOrigemAnimalFalse();

    // 🔥 Query dinâmica por restrição (JPQL)
    @Query("""
        SELECT i FROM Ingrediente i
        WHERE 
        (:restricao = 'GLUTEN' AND i.contemGluten = false) OR
        (:restricao = 'LACTOSE' AND i.contemLactose = false) OR
        (:restricao = 'ACUCAR' AND i.contemAcucar = false) OR
        (:restricao = 'VEGANO' AND i.origemAnimal = false)
    """)
    List<Ingrediente> filtrarPorRestricao(String restricao);
}