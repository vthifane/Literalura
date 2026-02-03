package com.alura.literalura.principal;

import com.alura.literalura.model.*;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LivroRepository;
import com.alura.literalura.service.ConsumirApi;
import com.alura.literalura.service.ConverteDados;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private ConsumirApi consumo = new ConsumirApi();
    private ConverteDados conversor = new ConverteDados();
    private final String ENDERECO = "https://gutendex.com/books/?search=";
    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    public Principal(LivroRepository livroRepository, AutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;

    }

    public void menu() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("""
                    ****************** Literalura *******************
                    
                    Escolha uma das opções:
                    
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em um determinado ano
                    5 - Listar livros em um determinado idioma
                    
                    0 - Sair
                    
                    *************************************************
                    """);

            try {
                opcao = leitura.nextInt();
                leitura.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("\nA opção deve ser um número");
                leitura.nextLine();
            }

            switch (opcao) {
                case 1 -> buscaECadastroTitulo();
                case 2 -> listarLivrosRegistrados();
                case 3 -> listarAutoresRegistrados();
                case 4 -> listarAutoresVivosPorAno();
                case 5 -> listarLivrosPorIdioma();
                case 0 -> System.out.println("Finalizando");
            }
        }
    }

    private void buscaECadastroTitulo() {
        System.out.println("Digite o título do livro: ");
        var tituloLivro = leitura.nextLine().toLowerCase();

        var json = consumo.dadosApi(
                ENDERECO + tituloLivro
                        .replace(" ", "+"));
        DadosGutendex dados = conversor.obterDados(json, DadosGutendex.class);

        if (dados.resultado() == null || dados.resultado().isEmpty()) {
            System.out.println("Livro não encontrado.");
            return;
        }
        DadosLivro dadosLivro = dados.resultado().getFirst();

        DadosAutor dadosAutor = dadosLivro.autores().getFirst();
        Autor autor = autorRepository.findByNome(dadosAutor.nome())
                .orElseGet(() -> autorRepository.save(new Autor(dadosAutor)));

        if (livroRepository.existsByTitulo(dadosLivro.titulo())) {
            Livro livro = livroRepository.findByTitulo(dadosLivro.titulo()).get();
            System.out.println(livro);
        } else {
            Livro livro = new Livro(dadosLivro, autor);
            livroRepository.save(livro);
            System.out.println(livro);
        }
    }

    private void listarLivrosRegistrados() {
        List<Livro> livros = livroRepository.findAll();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro registrado ainda.");
        } else {
            System.out.println("Lista de Livros: \n");
            livros.forEach(System.out::println);
        }
    }

    private void listarAutoresRegistrados() {

        List<Autor> autor = autorRepository.findAll();

        if (autor.isEmpty()) {
            System.out.println("Nenhum autor registrado ainda.");

        } else {
            System.out.println("Lista de Autores: \n");
            autor.forEach(System.out::println);
        }
    }

    private void listarAutoresVivosPorAno() {
        System.out.println("Digite o ano que deseja buscar: ");
        while(true) {
            try {
                var anoBuscado = leitura.nextInt();
                leitura.nextLine();

                List<Autor> autores = autorRepository.autoresVivosNoAno(anoBuscado);
                if (!autores.isEmpty()) {
                    autores.forEach(System.out::println);
                } else {
                    System.out.println("Nenhum dos autores registrados no repositório vivos no ano: " + anoBuscado);
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("\nO ano deve ser um número");
                leitura.nextLine();
            }
        }
    }

    private void listarLivrosPorIdioma() {
        String idioma;
        while (true) {
            System.out.println("""
                    Qual dos idiomas abaixo deseja buscar?
                    
                    pt
                    es
                    fr
                    en""");

            idioma = leitura.nextLine().toLowerCase();
            if (!idioma.isEmpty() && idioma.equals("pt") || idioma.equals("es") || idioma.equals("fr") || idioma.equals("en")) {
                break;
            }
            System.out.println("Insira um idioma válido!\n");
        }
        List<Livro> livros = livroRepository.findByIdioma(idioma);
        if (!livros.isEmpty()) {
            livros.forEach(System.out::println);
        } else {
            System.out.println("Nenhum livro encontrado para este idioma: " + idioma);
        }
    }
}


