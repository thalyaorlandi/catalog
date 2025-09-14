package com.example.catalog.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.URL;

@Entity
@Table(name = "filmes")
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título é obrigatório")
    private String titulo;

    @NotBlank(message = "O diretor é obrigatório")
    private String diretor;

    private String descricao;

    @Min(value = 1888, message = "Ano deve ser maior ou igual a 1888")
    @Max(value = 2100, message = "Ano deve ser menor que 2100")
    private int ano;

    @URL(message = "URL da capa inválida")
    private String capaUrl;


    public Filme() {
    }

    public Filme(String titulo, String diretor, String descricao, Integer ano, String capaUrl) {
        this.titulo = titulo;
        this.diretor = diretor;
        this.descricao = descricao;
        this.ano = ano;
        this.capaUrl = capaUrl;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public String getCapaUrl() {
        return capaUrl;
    }

    public void setCapaUrl(String capaUrl) {
        this.capaUrl = capaUrl;
    }
}