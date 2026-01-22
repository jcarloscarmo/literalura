package com.alura.literalura.controller;

import com.alura.literalura.model.Autor;
import com.alura.literalura.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutorController {

    @Autowired
    private AutorRepository repository;

    @GetMapping
    public List<Autor> listarTodos() {
        return repository.findAll();
    }

    @GetMapping("/vivos")
    public List<Autor> listarVivosNoAno(@RequestParam int ano) {
        return repository.autoresVivosNoAno(ano);
    }
}