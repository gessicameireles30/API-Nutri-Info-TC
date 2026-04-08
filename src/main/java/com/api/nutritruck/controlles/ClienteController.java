package com.api.nutritruck.controlles;

import com.api.nutritruck.dto.ClienteDTO;
import com.api.nutritruck.model.Cliente;
import com.api.nutritruck.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<ClienteDTO> listar() {
        return clienteService.listarTodos()
                .stream()
                .map(c -> new ClienteDTO(
                        c.getIdUsuario(),
                        c.getNome(),
                        c.getEmail(),
                        c.getTelefone(),
                        c.getCpf(),
                        c.isPrimeiroAcesso(),
                        c.isAtivo()
                ))
                .toList();
    }

    @GetMapping("/{id}")
    public ClienteDTO buscar(@PathVariable Long id) {
        Cliente c = clienteService.buscarPorId(id);

        return new ClienteDTO(
                c.getIdUsuario(),
                c.getNome(),
                c.getEmail(),
                c.getTelefone(),
                c.getCpf(),
                c.isPrimeiroAcesso(),
                c.isAtivo()
        );
    }

    @PostMapping
    public Cliente cadastrar(@RequestBody Cliente cliente) {
        return clienteService.cadastrar(cliente);
    }

    @PutMapping("/{id}")
    public Cliente atualizar(@PathVariable Long id, @RequestBody Cliente cliente) {
        return clienteService.atualizar(id, cliente);
    }

    @PatchMapping("/{id}/desativar")
    public void desativar(@PathVariable Long id) {
        clienteService.desativar(id);
    }


}