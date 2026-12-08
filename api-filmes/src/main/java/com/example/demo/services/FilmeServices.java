package com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.exceptions.FilmeDuplicadoException;
import com.example.demo.exceptions.FilmeNaoEncontradoException;
import com.example.demo.models.Filme;
import com.example.demo.repositories.FilmeRepository;

@Service
public class FilmeServices {

    private final FilmeRepository filmeRepository;

    public FilmeServices(FilmeRepository filmeRepository) {
        this.filmeRepository = filmeRepository;
    }

    @Transactional
    public Filme saveFilme(Filme filme) {
        if (filmeRepository.findByTituloIgnoreCase(filme.getTitulo()).isPresent()) {
            throw new FilmeDuplicadoException(filme.getTitulo());
        }
        return filmeRepository.save(filme);
    }

    @Transactional(readOnly = true)
    public List<Filme> getAllFilmes() {
        return filmeRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Filme getFilmeById(Long id) {
        return filmeRepository.findById(id)
                .orElseThrow(() -> new FilmeNaoEncontradoException(id));
    }

    @Transactional
    public Filme updateFilme(Long id, Filme dados) {
        Filme filme = getFilmeById(id);

        filmeRepository.findByTituloIgnoreCase(dados.getTitulo())
                .filter(outro -> !outro.getId().equals(id))
                .ifPresent(outro -> {
                    throw new FilmeDuplicadoException(dados.getTitulo());
                });

        filme.setTitulo(dados.getTitulo());
        filme.setDiretor(dados.getDiretor());
        filme.setAnoLancamento(dados.getAnoLancamento());
        filme.setGenero(dados.getGenero());
        filme.setNota(dados.getNota());
        return filmeRepository.save(filme);
    }

    @Transactional
    public void deleteFilme(Long id) {
        Filme filme = getFilmeById(id);
        filmeRepository.delete(filme);
    }
}
