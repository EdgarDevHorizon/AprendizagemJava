package com.example.demo.exceptions;

public class FilmeNaoEncontradoException extends RuntimeException {

    public FilmeNaoEncontradoException(Long id) {
        super("Filme com id " + id + " não encontrado.");
    }
}
