
package exercicio5;

public class MainAnimal {
    public static void main(String[] args) {
        // Criando alguns animais do zoológico
        Animal a1 = new Animal("Leão Africano", "Carnívoro");
        Animal a2 = new Animal("Elefante", "Herbívoro");
        Animal a3 = new Animal("Cachorro", "Onívoro");

        // Exibindo dados e som
        System.out.println(a1);
        System.out.println("Som: " + a1.emitirSom());

        System.out.println("\n" + a2);
        System.out.println("Som: " + a2.emitirSom());

        System.out.println("\n" + a3);
        System.out.println("Som: " + a3.emitirSom());

        // Atualizando dados
        a3.setNome("Gato doméstico");
        a3.setTipoAlimentacao("Carnívoro");
        System.out.println("\nApós atualização:");
        System.out.println(a3);
        System.out.println("Som: " + a3.emitirSom());

        // Testando validações
        try {
            Animal invalido = new Animal(" ", "Insetívoro");
        } catch (IllegalArgumentException e) {
            System.out.println("\nEntrada inválida: " + e.getMessage());
        }
    }
}