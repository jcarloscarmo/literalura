package com.alura.literalura.principal;

import com.alura.literalura.model.Autor;
import com.alura.literalura.model.Livro;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LivroRepository;
import com.alura.literalura.service.LivroService;

import java.util.List;
import java.util.Scanner;

public class Principal {

    private final LivroService livroService;
    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final Scanner leitura = new Scanner(System.in);

    public Principal(LivroService livroService, LivroRepository livroRepository, AutorRepository autorRepository) {
        this.livroService = livroService;
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    public void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    
                    ----------------------------------
                    1 - Buscar livro pelo título (API)
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em um determinado ano
                    5 - Listar livros em um determinado idioma
                    6 - Listar TOP 10 livros mais baixados
                    7 - Exibir estatísticas do banco
                    8 - Buscar autor por nome
                    0 - Sair
                    ----------------------------------
                    Escolha uma opção: 
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {
                case 1 -> buscarLivroWeb();
                case 2 -> listarLivrosRegistrados();
                case 3 -> listarAutoresRegistrados();
                case 4 -> listarAutoresVivos();
                case 5 -> listarLivrosPorIdioma();
                case 6 -> listarTop10();
                case 7 -> gerarEstatisticas();
                case 8 -> buscarAutorPorNome();

                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida");
            }
        }
    }

    private void buscarLivroWeb() {
        System.out.println("Digite o nome do livro para busca:");
        var nomeLivro = leitura.nextLine();
        livroService.buscarEGuardarLivro(nomeLivro);
    }

    private void listarLivrosRegistrados() {
        List<Livro> livros = livroRepository.findAll();
        livros.forEach(System.out::println);
    }

    private void listarAutoresRegistrados() {
        List<Autor> autores = autorRepository.findAll();
        autores.forEach(System.out::println);
    }

    private void listarAutoresVivos() {
        System.out.println("Insira o ano que deseja pesquisar:");
        var ano = leitura.nextInt();
        leitura.nextLine();

        List<Autor> autores = autorRepository.autoresVivosNoAno(ano);
        if (autores.isEmpty()) {
            System.out.println("Nenhum autor vivo encontrado neste ano.");
        } else {
            autores.forEach(System.out::println);
        }
    }

    private void listarLivrosPorIdioma() {
        System.out.println("Insira o idioma para busca (es, en, fr, pt):");
        var idiomaString = leitura.nextLine();

        try {
            // 1. Converte a String (ex: "pt") para o Enum (Idioma.PORTUGUES)
            var idiomaEnum = com.alura.literalura.model.Idioma.fromString(idiomaString);

            // 2. Chama o repository passando o Enum correto
            List<Livro> livros = livroRepository.findByIdioma(idiomaEnum);

            if (livros.isEmpty()) {
                System.out.println("Nenhum livro encontrado nesse idioma.");
            } else {
                livros.forEach(System.out::println);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Idioma não encontrado ou inválido. Tente 'pt', 'en', 'es' ou 'fr'.");
        }
    }

    private void listarTop10() {
        System.out.println("----- TOP 10 LIVROS MAIS BAIXADOS -----");
        List<Livro> livros = livroRepository.findTop10ByOrderByNumeroDownloadsDesc();
        livros.forEach(System.out::println);
    }

    private void gerarEstatisticas() {
        System.out.println("----- ESTATÍSTICAS DOS LIVROS -----");
        var livros = livroRepository.findAll();

        // Uso de DoubleSummaryStatistics para pegar tudo de uma vez
        var estatisticas = livros.stream()
                .mapToDouble(Livro::getNumeroDownloads)
                .summaryStatistics();

        System.out.println("Quantidade de livros: " + estatisticas.getCount());
        System.out.println("Média de downloads: " + estatisticas.getAverage());
        System.out.println("Máximo de downloads: " + estatisticas.getMax());
        System.out.println("Mínimo de downloads: " + estatisticas.getMin());
    }

    private void buscarAutorPorNome() {
        System.out.println("Digite o nome do autor que deseja buscar:");
        var nome = leitura.nextLine();

        List<Autor> autores = autorRepository.findByNomeContainingIgnoreCase(nome);

        if (autores.isEmpty()) {
            System.out.println("Nenhum autor encontrado com esse nome no banco.");
        } else {
            System.out.println("--- Autores Encontrados ---");
            autores.forEach(System.out::println);
        }
    }
}