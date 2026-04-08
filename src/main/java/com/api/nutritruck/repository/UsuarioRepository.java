package com.api.nutritruck.repository;

import com.api.nutritruck.model.Cliente;
import com.api.nutritruck.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    Optional<Cliente> findByCpf(String cpf);
}