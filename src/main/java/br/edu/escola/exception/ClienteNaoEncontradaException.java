package br.edu.escola.exception;

public class ClienteNaoEncontradaException extends RuntimeException {

    public ClienteNaoEncontradaException(Long id) {
        super("Cliente " + id + " não encontrado");
    }
}