package com.alura.literalura.controller;

import com.alura.literalura.model.Idioma;
import com.alura.literalura.model.Livro;
import com.alura.literalura.repository.LivroRepository;
import com.alura.literalura.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroService service;

    @Autowired
    private LivroRepository repository;

    // Endpoint para o Frontend listar tudo
    @GetMapping
    public List<Livro> listarTodos() {
        return repository.findAll();
    }

    // Endpoint para o Frontend pegar o Top 10
    @GetMapping("/top10")
    public List<Livro> top10() {
        return repository.findTop10ByOrderByNumeroDownloadsDesc();
    }

    // Endpoint para o Frontend buscar na API externa e salvar
    @PostMapping("/buscar")
    public ResponseEntity<String> buscarLivro(@RequestParam String titulo) {
        boolean encontrou = service.buscarEGuardarLivro(titulo);
        if (encontrou) {
            return ResponseEntity.ok("Livro salvo com sucesso!");
        } else {
            return ResponseEntity.status(404).body("Livro não encontrado na biblioteca pública.");
        }
    }




    @GetMapping("/idioma")
    public List<Livro> listarPorIdioma(@RequestParam String idioma) {
        // Converte a string "pt" que vem do front para o Enum correspondente
        var idiomaEnum = Idioma.fromString(idioma);
        return repository.findByIdioma(idiomaEnum);
    }
}