
package exercicio3;

/**
 * Exercício 3 - Classe Livro
 * Atributos: título, autor, númeroDePaginas
 * Método: exibirDetalhes() - mostra informações amigáveis do livro.
 */
public class Livro {
    private String titulo;
    private String autor;
    private int numeroDePaginas;

    /**
     * Construtor com validações.
     */
    public Livro(String titulo, String autor, int numeroDePaginas) {
        setTitulo(titulo);
        setAutor(autor);
        setNumeroDePaginas(numeroDePaginas);
    }

    // Getters
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getNumeroDePaginas() { return numeroDePaginas; }

    // Setters com validações
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título não pode ser vazio ou nulo.");
        }
        this.titulo = titulo.trim();
    }

    public void setAutor(String autor) {
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("O autor não pode ser vazio ou nulo.");
        }
        this.autor = autor.trim();
    }

    public void setNumeroDePaginas(int numeroDePaginas) {
        if (numeroDePaginas <= 0) {
            throw new IllegalArgumentException("O número de páginas deve ser positivo.");
        }
        this.numeroDePaginas = numeroDePaginas;
    }

    /**
     * Exibe uma string com os detalhes do livro no formato amigável
     * para uma biblioteca digital.
     */
    public String exibirDetalhes() {
        return String.format(
            "Livro: \"%s\"\nAutor: %s\nPáginas: %d",
            titulo, autor, numeroDePaginas
        );
    }

    @Override
    public String toString() {
        return String.format("Livro{titulo='%s', autor='%s', paginas=%d}",
                titulo, autor, numeroDePaginas);
    }
}