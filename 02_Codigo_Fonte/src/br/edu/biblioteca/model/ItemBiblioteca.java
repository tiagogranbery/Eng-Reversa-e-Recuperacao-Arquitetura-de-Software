package br.edu.biblioteca.model;

public abstract class ItemBiblioteca {
    private final int id;
    private String titulo;
    private int ano;

    protected ItemBiblioteca(int id, String titulo, int ano) {
        this.id = id;
        this.titulo = titulo;
        this.ano = ano;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public abstract String getTipo();
}

