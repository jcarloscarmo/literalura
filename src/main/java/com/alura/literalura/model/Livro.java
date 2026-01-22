package com.alura.literalura.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;

    @Enumerated(EnumType.STRING) // <--- MUDANÇA AQUI: Salva o nome do Enum no banco
    private Idioma idioma;

    private Double numeroDownloads;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

    public Livro() {}

    public Livro(DadosLivro dados, Autor autor) {
        this.titulo = dados.titulo();
        this.autor = autor;
        // MUDANÇA AQUI: Usa o método estático para converter string da API em Enum
        this.idioma = Idioma.fromString(dados.idiomas().isEmpty() ? "unknown" : dados.idiomas().get(0));
        this.numeroDownloads = dados.numeroDownloads();
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Idioma getIdioma() { return idioma; } // Atualizado
    public void setIdioma(Idioma idioma) { this.idioma = idioma; } // Atualizado

    public Double getNumeroDownloads() { return numeroDownloads; }
    public void setNumeroDownloads(Double numeroDownloads) { this.numeroDownloads = numeroDownloads; }
    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }

    @Override
    public String toString() {
        return """
                ----- LIVRO -----
                Titulo: %s
                Autor: %s
                Idioma: %s
                Número de downloads: %f
                -----------------
                """.formatted(titulo, autor.getNome(), idioma, numeroDownloads);
    }
}