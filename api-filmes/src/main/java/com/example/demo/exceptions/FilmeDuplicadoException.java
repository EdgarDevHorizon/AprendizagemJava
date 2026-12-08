package com.example.demo.exceptions;

public class FilmeDuplicadoException extends RuntimeException {

    public FilmeDuplicadoException(String titulo) {
        super("Já existe um filme cadastrado com o título \"" + titulo + "\".");
    }
}
