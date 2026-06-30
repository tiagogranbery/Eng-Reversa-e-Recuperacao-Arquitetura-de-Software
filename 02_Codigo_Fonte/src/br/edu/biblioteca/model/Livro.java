package br.edu.biblioteca.model;

public class Livro extends ItemBiblioteca {
    private String autor;
    private String categoria;

    public Livro(int id, String titulo, String autor, int ano, String categoria) {
        super(id, titulo, ano);
        this.autor = autor;
        this.categoria = categoria;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String getTipo() {
        return "Livro";
    }
}

