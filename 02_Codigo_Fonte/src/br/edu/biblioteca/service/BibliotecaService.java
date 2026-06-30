package br.edu.biblioteca.service;

import java.util.List;

import br.edu.biblioteca.model.Livro;
import br.edu.biblioteca.repository.Repositorio;

public class BibliotecaService {
    private final Repositorio<Livro> repository;
    private int proximoId = 1;

    public BibliotecaService(Repositorio<Livro> repository) {
        this.repository = repository;
        cadastrarLivro("Engenharia de Software", "Ian Sommerville", 2019, "Tecnologia");
        cadastrarLivro("Clean Code", "Robert C. Martin", 2008, "Programacao");
    }

    public Livro cadastrarLivro(String titulo, String autor, int ano, String categoria) {
        validarTexto(titulo, "titulo");
        validarTexto(autor, "autor");
        validarTexto(categoria, "categoria");

        if (ano < 1400 || ano > 2100) {
            throw new IllegalArgumentException("Ano invalido.");
        }

        Livro livro = new Livro(proximoId++, titulo.trim(), autor.trim(), ano, categoria.trim());
        repository.salvar(livro);
        return livro;
    }

    public List<Livro> listarLivros() {
        return repository.listarTodos();
    }

    public boolean removerLivro(int id) {
        return repository.removerPorId(id);
    }

    public String gerarResumo() {
        List<Livro> livros = listarLivros();
        return "Total de livros cadastrados: " + livros.size();
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o campo " + campo + ".");
        }
    }
}

