package com.alura.literalura.model;
import jakarta.persistence.*;

@Entity
@Table(name = "livros")
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;

    private Integer numeroDowloads;
    private String idioma;

    @ManyToOne
    private Autor autor;

    public Livro(){}

    public Livro(DadosLivro dadosLivro, Autor autor) {
        this.titulo = dadosLivro.titulo();
        this.numeroDowloads = dadosLivro.numeroDowloads();
        this.idioma = null;
        if(dadosLivro.idiomas() != null && !dadosLivro.idiomas().isEmpty()) {
            this.idioma = dadosLivro.idiomas().getFirst();
        }
        this.autor = autor;
    }

    public Long getId() {
        return id;
    }
    public String getTitulo() {
        return titulo;
    }
    public Integer getNumeroDowloads() {
        return numeroDowloads;
    }
    public String getIdioma() {
        return idioma;
    }
    public Autor getAutor() {
        return autor;
    }
    public void setAutor(Autor autorDoLivro) {
        this.autor = autorDoLivro;
    }

    @Override
    public String toString() {
        return "-------LIVRO-------\n"+ "Livro: " + titulo + "\nAutor: " + autor.getNome() + "\nIdioma: " + idioma + "\nNúmero dowloads: " + numeroDowloads + "\n------------------";
    }
}
