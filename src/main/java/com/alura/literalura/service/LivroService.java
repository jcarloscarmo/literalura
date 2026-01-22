package com.alura.literalura.service;

import com.alura.literalura.model.*;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private AutorRepository autorRepository;

    private final ConsumoApi consumoApi = new ConsumoApi();
    private final ConverteDados conversor = new ConverteDados();
    private final String ENDERECO = "https://gutendex.com/books/?search=";

    public boolean buscarEGuardarLivro(String nomeLivro) {
        String json = consumoApi.obterDados(ENDERECO + nomeLivro.replace(" ", "+"));
        DadosGutendex dados = conversor.obterDados(json, DadosGutendex.class);

        if (dados.resultados().isEmpty()) {
            System.out.println("Livro não encontrado na API.");
            return false; // <--- AVISA QUE FALHOU
        }

        DadosLivro dadosLivro = dados.resultados().get(0);
        DadosAutor dadosAutor = dadosLivro.autores().get(0); // Pega o primeiro autor

        // 1. Verifica se o Autor já existe no banco
        Autor autor = autorRepository.findByNome(dadosAutor.nome())
                .orElseGet(() -> {
                    // Se não existir, cria e salva um novo
                    Autor novoAutor = new Autor(dadosAutor.nome(), dadosAutor.anoNascimento(), dadosAutor.anoFalecimento());
                    return autorRepository.save(novoAutor);
                });

        // 2. Salva o Livro vinculado ao Autor (se ainda não existir o livro, opcional, mas vamos focar no happy path)
        Livro livro = new Livro(dadosLivro, autor);
        livroRepository.save(livro);

        return true;
    }
}