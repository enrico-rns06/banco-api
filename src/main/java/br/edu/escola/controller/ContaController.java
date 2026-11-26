package br.edu.escola.controller;

import br.edu.escola.dto.ContaDTO;
import br.edu.escola.dto.ContaRequest;
import br.edu.escola.mapper.ContaMapper;
import br.edu.escola.modelo.Conta;
import br.edu.escola.service.ContaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/contas")
public class ContaController {

    private final ContaService service;

    public ContaController(ContaService service) {
        this.service = service;
    }

    @GetMapping
    public List<ContaDTO> listar() {
        return service.listar().stream()
                .map(ContaMapper::paraDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public ContaDTO buscarPorId(@PathVariable Long id) {
        Conta conta = service.buscarPorId(id);
        return ContaMapper.paraDTO(conta);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContaDTO criar(@Valid @RequestBody ContaRequest r) {
        Conta conta = service.criar(r);
        return ContaMapper.paraDTO(conta);
    }

    @PutMapping("/{id}")
    public ContaDTO atualizar(@PathVariable Long id, @Valid @RequestBody ContaRequest r) {
        Conta conta = service.atualizar(id, r);
        return ContaMapper.paraDTO(conta);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        service.remover(id);
    }
}