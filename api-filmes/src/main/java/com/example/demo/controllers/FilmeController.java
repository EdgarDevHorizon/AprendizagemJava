package com.example.demo.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Filme;
import com.example.demo.services.FilmeServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/filmes")
public class FilmeController {

    private final FilmeServices filmeServices;

    public FilmeController(FilmeServices filmeServices) {
        this.filmeServices = filmeServices;
    }

    @PostMapping
    public ResponseEntity<Filme> createFilme(@Valid @RequestBody Filme filme) {
        Filme salvo = filmeServices.saveFilme(filme);
        return ResponseEntity.created(URI.create("/api/filmes/" + salvo.getId())).body(salvo);
    }

    @GetMapping
    public List<Filme> getAllFilmes() {
        return filmeServices.getAllFilmes();
    }

    @GetMapping("/{id}")
    public Filme getFilmeById(@PathVariable Long id) {
        return filmeServices.getFilmeById(id);
    }

    @PutMapping("/{id}")
    public Filme updateFilme(@PathVariable Long id, @Valid @RequestBody Filme filme) {
        return filmeServices.updateFilme(id, filme);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFilme(@PathVariable Long id) {
        filmeServices.deleteFilme(id);
        return ResponseEntity.noContent().build();
    }
}
