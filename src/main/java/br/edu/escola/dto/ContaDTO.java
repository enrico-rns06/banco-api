package br.edu.escola.dto;

import java.math.BigDecimal;

public record ContaDTO(
        Long id,
        String titular,
        BigDecimal saldo
) {}