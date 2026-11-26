package br.edu.escola.exception;

public class ContaNaoEncontradaException extends RuntimeException {

    public ContaNaoEncontradaException(Long id) {
        super("Conta " + id + " não encontrada");
    }
}