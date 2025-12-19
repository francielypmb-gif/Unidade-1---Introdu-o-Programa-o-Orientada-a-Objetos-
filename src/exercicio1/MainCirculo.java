
package exercicio1;

public class MainCirculo {
    public static void main(String[] args) {
        Circulo c1 = new Circulo(5.0);
        System.out.println("Círculo inicial:");
        System.out.println(c1);

        c1.setRaio(7.5);
        System.out.println("\nApós atualizar o raio para 7.5:");
        System.out.println("Raio: " + c1.getRaio());
        System.out.printf("Área: %.4f%n", c1.calcularArea());
        System.out.printf("Perímetro: %.4f%n", c1.calcularPerimetro());

        try {
            Circulo cInvalido = new Circulo(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("\nTentativa inválida: " + e.getMessage());
        }
    }
}
