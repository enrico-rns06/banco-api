package br.edu.escola.repository;

import br.edu.escola.modelo.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaRepository extends JpaRepository<Conta, Long> {
}
