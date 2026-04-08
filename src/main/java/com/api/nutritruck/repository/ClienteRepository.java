package com.api.nutritruck.repository;

import com.api.nutritruck.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {


    Optional<Cliente> findByGoogleId(String googleId);

    Optional<Cliente> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<Cliente> findByCpf(String cpf);

    boolean existsByCpf(String cpf);

}