
package exercicio4;

public class MainRetangulo {
    public static void main(String[] args) {
        // Exemplo: terrenos com diferentes medidas
        Retangulo r1 = new Retangulo(10.0, 5.0);
        System.out.println("Terreno 1:");
        System.out.println(r1);

        // Atualizando medidas para simular outro terreno
        r1.setComprimento(12.5);
        r1.setLargura(7.0);
        System.out.println("\nTerreno 1 após atualização:");
        System.out.printf("Comprimento: %.2f | Largura: %.2f%n", r1.getComprimento(), r1.getLargura());
        System.out.printf("Área: %.2f%n", r1.calcularArea());
        System.out.printf("Perímetro: %.2f%n", r1.calcularPerimetro());

        // Outro exemplo
        Retangulo r2 = new Retangulo(20.0, 8.0);
        System.out.println("\nTerreno 2:");
        System.out.println(r2);

        // Testando validação
        try {
            Retangulo invalido = new Retangulo(-3.0, 4.0);
        } catch (IllegalArgumentException e) {
            System.out.println("\nEntrada inválida: " + e.getMessage());
        }
    }
}
