package com.senai.biblioteca.model;

import javax.persistence.*;

@Entity
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 160)
    private String nome;

    @Column(nullable = false, length = 100)
    private String genero;

    @Column(nullable = false, length = 100)
    private String localizacao;

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getGenero() { return genero; }
    public String getLocalizacao() { return localizacao; }

    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setGenero(String genero) { this.genero = genero; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
}
