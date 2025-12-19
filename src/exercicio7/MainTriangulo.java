
package exercicio7;

public class MainTriangulo {
    public static void main(String[] args) {
        // Exemplo educacional de triângulos
        Triangulo t1 = new Triangulo(10.0, 5.0);
        System.out.println("Triângulo 1:");
        System.out.println(t1);

        // Atualizando medidas
        t1.setBase(12.0);
        t1.setAltura(6.5);
        System.out.println("\nTriângulo 1 após atualização:");
        System.out.printf("Base: %.2f | Altura: %.2f%n", t1.getBase(), t1.getAltura());
        System.out.printf("Área: %.2f%n", t1.calcularArea());

        // Outro exemplo
        Triangulo t2 = new Triangulo(8.0, 3.0);
        System.out.println("\nTriângulo 2:");
        System.out.println(t2);

        // Testando validação
        try {
            Triangulo invalido = new Triangulo(-2.0, 4.0);
        } catch (IllegalArgumentException e) {
            System.out.println("\nEntrada inválida: " + e.getMessage());
        }
    }
}
