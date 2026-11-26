package br.edu.escola.mapper;

import br.edu.escola.dto.ClienteDTO;
import br.edu.escola.dto.ClienteRequest;
import br.edu.escola.modelo.Cliente;

public class ClienteMapper {

    // volta: Entity -> DTO (o cpf não é copiado)
    public static ClienteDTO paraDTO(Cliente cliente) {
        return new ClienteDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail()
        );
    }

    // ida: ClienteRequest -> Entity
    public static Cliente paraEntity(ClienteRequest r) {
        return new Cliente(r.nome(), r.email(), r.cpf());
    }
}