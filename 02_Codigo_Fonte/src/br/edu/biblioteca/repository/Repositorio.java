package br.edu.biblioteca.repository;

import java.util.List;
import java.util.Optional;

public interface Repositorio<T> {
    void salvar(T item);

    List<T> listarTodos();

    Optional<T> buscarPorId(int id);

    boolean removerPorId(int id);
}

