package com.api.nutritruck.service;

import com.api.nutritruck.model.Funcionario;
import com.api.nutritruck.model.Role;
import com.api.nutritruck.repository.FuncionarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;
    private final PasswordEncoder passwordEncoder;

    public FuncionarioService(FuncionarioRepository funcionarioRepository,
                              PasswordEncoder passwordEncoder) {
        this.funcionarioRepository = funcionarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Funcionario> listarTodos() {
        return funcionarioRepository.findAll();
    }

    public Funcionario buscarPorId(Long id) {
        return funcionarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
    }

    public Funcionario salvar(Funcionario funcionario) {

        if (funcionarioRepository.existsByEmail(funcionario.getEmail())) {
            throw new RuntimeException("Já existe funcionário com este email");
        }

        funcionario.setSenha(passwordEncoder.encode(funcionario.getSenha())); // 🔐 AQUI
        funcionario.setRole(Role.FUNCIONARIO);

        return funcionarioRepository.save(funcionario);
    }

    public Funcionario atualizar(Long id, Funcionario funcionario) {
        Funcionario existente = buscarPorId(id);

        existente.setNome(funcionario.getNome());
        existente.setEmail(funcionario.getEmail());
        existente.setTelefone(funcionario.getTelefone());
        existente.setFuncao(funcionario.getFuncao());

        return funcionarioRepository.save(existente);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        funcionarioRepository.deleteById(id);
    }
}