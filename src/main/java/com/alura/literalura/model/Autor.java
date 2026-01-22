package com.alura.literalura.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true) // Garante que não tenhamos autores duplicados com mesmo nome
    private String nome;

    private Integer anoNascimento;
    private Integer anoFalecimento;

    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonIgnore
    private List<Livro> livros = new ArrayList<>();

    // Construtor padrão (obrigatório para JPA)
    public Autor() {}

    // Construtor útil
    public Autor(String nome, Integer anoNascimento, Integer anoFalecimento) {
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.anoFalecimento = anoFalecimento;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Integer getAnoNascimento() { return anoNascimento; }
    public void setAnoNascimento(Integer anoNascimento) { this.anoNascimento = anoNascimento; }

    public Integer getAnoFalecimento() { return anoFalecimento; }
    public void setAnoFalecimento(Integer anoFalecimento) { this.anoFalecimento = anoFalecimento; }


    public List<Livro> getLivros() { return livros; }
    public void setLivros(List<Livro> livros) {
        this.livros = livros;
        // Mantém a consistência bidirecional
        for (Livro livro : livros) {
            livro.setAutor(this);
        }
    }

    @Override
    public String toString() {
        // Pega apenas os títulos para não imprimir o bloco gigante do Livro aqui dentro
        List<String> livrosTitulos = livros.stream()
                .map(Livro::getTitulo)
                .collect(Collectors.toList());

        return """
                Autor: %s
                Ano de nascimento: %s
                Ano de falecimento: %s
                Livros: %s
                """.formatted(nome, anoNascimento, anoFalecimento, livrosTitulos);
    }
}