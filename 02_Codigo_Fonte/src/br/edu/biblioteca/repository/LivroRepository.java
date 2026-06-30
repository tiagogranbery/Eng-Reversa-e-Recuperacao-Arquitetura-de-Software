package br.edu.biblioteca.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import br.edu.biblioteca.model.Livro;

public class LivroRepository implements Repositorio<Livro> {
    private final List<Livro> livros = new ArrayList<>();

    @Override
    public void salvar(Livro livro) {
        livros.add(livro);
    }

    @Override
    public List<Livro> listarTodos() {
        return new ArrayList<>(livros);
    }

    @Override
    public Optional<Livro> buscarPorId(int id) {
        return livros.stream()
                .filter(livro -> livro.getId() == id)
                .findFirst();
    }

    @Override
    public boolean removerPorId(int id) {
        return livros.removeIf(livro -> livro.getId() == id);
    }
}

