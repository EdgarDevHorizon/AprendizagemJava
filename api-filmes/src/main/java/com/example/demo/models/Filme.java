package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "filmes")
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título do filme é obrigatório")
    private String titulo;

    @NotBlank(message = "O diretor do filme é obrigatório")
    private String diretor;

    @NotNull(message = "O ano de lançamento do filme é obrigatório")
    @Min(value = 1895, message = "O ano de lançamento deve ser maior ou igual a 1895")
    private Integer anoLancamento;

    @NotBlank(message = "O gênero do filme é obrigatório")
    private String genero;

    @DecimalMin(value = "0.0", message = "A nota deve ser no mínimo 0")
    @DecimalMax(value = "10.0", message = "A nota deve ser no máximo 10")
    private Double nota = 0.0;

    public Filme() {
    }

    public Filme(String titulo, String diretor, Integer anoLancamento, String genero) {
        this.titulo = titulo;
        this.diretor = diretor;
        this.anoLancamento = anoLancamento;
        this.genero = genero;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }
}
