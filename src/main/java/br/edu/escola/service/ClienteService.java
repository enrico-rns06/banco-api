package br.edu.escola.service;

import br.edu.escola.dto.ClienteRequest;
import br.edu.escola.exception.ClienteNaoEncontradaException;
import br.edu.escola.mapper.ClienteMapper;
import br.edu.escola.modelo.Cliente;
import br.edu.escola.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public Cliente buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ClienteNaoEncontradaException(id));
    }

    public Cliente criar(ClienteRequest r) {
        Cliente novo = ClienteMapper.paraEntity(r);
        return repository.save(novo);
    }

    public List<Cliente> listar() {
        return repository.findAll();
    }

    @Transactional
    public Cliente atualizar(Long id, ClienteRequest r) {
        Cliente cliente = buscarPorId(id);
        cliente.atualizar(r.nome(), r.email(), r.cpf());
        return cliente;
    }

    public void remover(Long id) {
        Cliente cliente = buscarPorId(id);
        repository.delete(cliente);
    }
}