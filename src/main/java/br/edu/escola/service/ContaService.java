package br.edu.escola.service;

import br.edu.escola.dto.ContaRequest;
import br.edu.escola.exception.ContaNaoEncontradaException;
import br.edu.escola.mapper.ContaMapper;
import br.edu.escola.modelo.Conta;
import br.edu.escola.repository.ContaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContaService {

    private final ContaRepository repository;

    public ContaService(ContaRepository repository) {
        this.repository = repository;
    }

    public Conta buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ContaNaoEncontradaException(id));
    }

    public Conta criar(ContaRequest r) {
        Conta nova = ContaMapper.paraEntity(r);
        return repository.save(nova);
    }

    public List<Conta> listar() {
        return repository.findAll();
    }

    @Transactional
    public Conta atualizar(Long id, ContaRequest r) {
        Conta conta = buscarPorId(id);
        conta.atualizar(r.titular(),r.saldo());
        return conta;
    }

    public void remover(Long id) {
        Conta conta = buscarPorId(id);
        repository.delete(conta);
    }
}