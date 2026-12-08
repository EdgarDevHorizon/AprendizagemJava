package com.example.demo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.repositories.FilmeRepository;

@SpringBootTest
@AutoConfigureMockMvc
class FilmeControllerTests {

    private static final String MATRIX = """
            {"titulo": "Matrix", "diretor": "Lana e Lilly Wachowski", "anoLancamento": 1999, "genero": "Ficção científica", "nota": 9.0}
            """;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FilmeRepository filmeRepository;

    @BeforeEach
    void limparBanco() {
        filmeRepository.deleteAll();
    }

    private String criarMatrix() throws Exception {
        return mockMvc.perform(post("/api/filmes").contentType(MediaType.APPLICATION_JSON).content(MATRIX))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getHeader("Location");
    }

    @Test
    void deveCadastrarFilme() throws Exception {
        mockMvc.perform(post("/api/filmes").contentType(MediaType.APPLICATION_JSON).content(MATRIX))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.titulo").value("Matrix"));
    }

    @Test
    void deveRecusarTituloDuplicado() throws Exception {
        criarMatrix();
        mockMvc.perform(post("/api/filmes").contentType(MediaType.APPLICATION_JSON).content(MATRIX))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.erro").exists());
    }

    @Test
    void deveRecusarDadosInvalidos() throws Exception {
        String invalido = """
                {"titulo": "", "diretor": "Alguém", "anoLancamento": 1800, "genero": "Drama"}
                """;
        mockMvc.perform(post("/api/filmes").contentType(MediaType.APPLICATION_JSON).content(invalido))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.campos.titulo").exists())
                .andExpect(jsonPath("$.campos.anoLancamento").exists());
    }

    @Test
    void deveListarEBuscarPorId() throws Exception {
        String location = criarMatrix();
        mockMvc.perform(get("/api/filmes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
        mockMvc.perform(get(location))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Matrix"));
    }

    @Test
    void deveRetornar404ParaFilmeInexistente() throws Exception {
        mockMvc.perform(get("/api/filmes/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deveAtualizarFilme() throws Exception {
        String location = criarMatrix();
        String atualizado = """
                {"titulo": "Matrix Reloaded", "diretor": "Lana e Lilly Wachowski", "anoLancamento": 2003, "genero": "Ficção científica", "nota": 7.5}
                """;
        mockMvc.perform(put(location).contentType(MediaType.APPLICATION_JSON).content(atualizado))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Matrix Reloaded"))
                .andExpect(jsonPath("$.anoLancamento").value(2003));
    }

    @Test
    void deveExcluirFilme() throws Exception {
        String location = criarMatrix();
        mockMvc.perform(delete(location)).andExpect(status().isNoContent());
        mockMvc.perform(get(location)).andExpect(status().isNotFound());
    }
}
