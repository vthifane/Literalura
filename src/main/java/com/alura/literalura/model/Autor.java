package com.alura.literalura.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "autores")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String nome;

    private Integer anoDeNascimento;
    private Integer anoDaMorte;

    //poderia ser ManyToOne
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Livro> livros = new ArrayList<>();

    public Autor() {
    }

    public Autor(DadosAutor dadosDoAutor){
        this.nome = dadosDoAutor.nome();
        this.anoDeNascimento = dadosDoAutor.anoDeNascimento();
        this.anoDaMorte = dadosDoAutor.anoDaMorte();
    }

    public Long getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    public Integer getAnoDeNascimento() {
        return anoDeNascimento;
    }
    public Integer getAnoDaMorte() {
        return anoDaMorte;
    }
    public List<Livro> getLivros() {
        return livros;
    }

    @Override
    public String toString() {
        return ( nome == null  || nome.isEmpty() ) ?
                "Não encontrado" : nome + "\nAno de nascimento: " + anoDeNascimento + "\nAno de falecimento: " + anoDaMorte + "Livros: " + "\n";
    }

}
