
package exercicio3;

public class MainLivro {
    public static void main(String[] args) {
        // Criando alguns livros para a biblioteca digital
        Livro l1 = new Livro("Dom Casmurro", "Machado de Assis", 256);
        Livro l2 = new Livro("O Hobbit", "J.R.R. Tolkien", 310);

        // Exibindo detalhes
        System.out.println(l1.exibirDetalhes());
        System.out.println();
        System.out.println(l2.exibirDetalhes());

        // Atualizando dados do livro
        l2.setNumeroDePaginas(320);
        System.out.println("\nApós atualização de páginas:");
        System.out.println(l2.exibirDetalhes());

        // Testando validações
        try {
            Livro invalido = new Livro("   ", "Autor X", -50);
               } catch (IllegalArgumentException e) {
            System.out.println("\nEntrada inválida: " + e.getMessage());
        }
    }
}
