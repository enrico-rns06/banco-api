package br.edu.escola.controller;

import br.edu.escola.dto.ClienteDTO;
import br.edu.escola.dto.ClienteRequest;
import br.edu.escola.mapper.ClienteMapper;
import br.edu.escola.modelo.Cliente;
import br.edu.escola.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @GetMapping
    public List<ClienteDTO> listar() {
        return service.listar().stream()
                .map(ClienteMapper::paraDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public ClienteDTO buscarPorId(@PathVariable Long id) {
        Cliente cliente = service.buscarPorId(id);
        return ClienteMapper.paraDTO(cliente);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteDTO criar(@Valid @RequestBody ClienteRequest r) {
        Cliente cliente = service.criar(r);
        return ClienteMapper.paraDTO(cliente);
    }

    @PutMapping("/{id}")
    public ClienteDTO atualizar(@PathVariable Long id, @Valid @RequestBody ClienteRequest r) {
        Cliente cliente = service.atualizar(id, r);
        return ClienteMapper.paraDTO(cliente);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        service.remover(id);
    }

}