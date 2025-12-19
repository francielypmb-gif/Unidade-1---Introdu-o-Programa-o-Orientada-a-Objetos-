
package exercicio7;

/**
 * Exercício 7 - Classe Triângulo
 * Atributos: base e altura.
 * Método: calcularArea() = (base * altura) / 2.
 * Validações: base e altura não podem ser negativas.
 */
public class Triangulo {
    private double base;
    private double altura;

    public Triangulo(double base, double altura) {
        setBase(base);
        setAltura(altura);
    }

    public double getBase() { return base; }
    public double getAltura() { return altura; }

    public void setBase(double base) {
        validarMedida(base, "base");
        this.base = base;
    }

    public void setAltura(double altura) {
        validarMedida(altura, "altura");
        this.altura = altura;
    }

    /**
     * Área do triângulo: (base * altura) / 2
     */
    public double calcularArea() {
        return (base * altura) / 2.0;
    }

    @Override
    public String toString() {
        return String.format("Triângulo{base=%.2f, altura=%.2f, área=%.2f}",
                               base, altura, calcularArea());
    }

    // --- Auxiliar ---
    private void validarMedida(double valor, String campo) {
        if (valor < 0) {
            throw new IllegalArgumentException("A " + campo + " não pode ser negativa.");
        }
    }
}