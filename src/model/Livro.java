package model;

public class Livro {
    private String titulo;
    private String autor;
    private String categoria;
    private int quantidadeDisponivel;

    public Livro(String titulo, String autor, String categoria, int quantidadeDisponivel) {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public void emprestar() {
        if (quantidadeDisponivel > 0) {
            quantidadeDisponivel--;
        }
    }

    public void devolver() {
        quantidadeDisponivel++;
    }

    @Override
    public String toString() {
        return "Título: " + titulo +
               " | Autor: " + autor +
               " | Categoria: " + categoria +
               " | Disponíveis: " + quantidadeDisponivel;
    }
}