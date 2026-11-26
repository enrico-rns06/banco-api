package br.edu.escola.mapper;

import br.edu.escola.dto.ContaDTO;
import br.edu.escola.dto.ContaRequest;
import br.edu.escola.modelo.Conta;

public class ContaMapper {

    // volta: Entity -> DTO
    public static ContaDTO paraDTO(Conta conta) {
        return new ContaDTO(
                conta.getId(),
                conta.getTitular(),
                conta.getSaldo()
        );
    }

    // ida: ContaRequest -> Entity
    public static Conta paraEntity(ContaRequest r) {
        return new Conta(r.titular(), r.saldo());
    }
}