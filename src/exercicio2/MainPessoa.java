
package exercicio2;

public class MainPessoa {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa("Franciely", 29);
        Pessoa p2 = new Pessoa("Carlos", 35);

        System.out.println(p1.cumprimentar());
        System.out.println(p2.cumprimentar());

        p2.setNome("Carlos Eduardo");
        p2.setIdade(36);
        System.out.println("\nApós atualização:");
        System.out.println(p2);
        System.out.println(p2.cumprimentar());

        try {
            Pessoa invalida = new Pessoa("   ", -1);
        } catch (IllegalArgumentException e) {
            System.out.println("\nEntrada inválida: " + e.getMessage());
        }
    }
}