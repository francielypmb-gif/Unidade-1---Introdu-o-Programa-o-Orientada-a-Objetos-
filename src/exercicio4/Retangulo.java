
package exercicio4;

/**
 * Exercício 4 - Classe Retângulo
 * Cenário: cálculo de áreas de terrenos.
 * Atributos: comprimento e largura.
 * Métodos: calcularArea() e calcularPerimetro().
 * Validações: valores não negativos.
 */
public class Retangulo {
    private double comprimento;
    private double largura;

    /**
     * Construtor com validação.
     */
    public Retangulo(double comprimento, double largura) {
        setComprimento(comprimento);
        setLargura(largura);
    }

    // Getters
    public double getComprimento() { return comprimento; }
    public double getLargura() { return largura; }

    // Setters com validação
    public void setComprimento(double comprimento) {
        validarMedida(comprimento, "comprimento");
        this.comprimento = comprimento;
    }

    public void setLargura(double largura) {
        validarMedida(largura, "largura");
        this.largura = largura;
    }

    /**
     * Área do retângulo: A = comprimento * largura
     */
    public double calcularArea() {
        return comprimento * largura;
    }

    /**
     * Perímetro do retângulo: P = 2 * (comprimento + largura)
     */
    public double calcularPerimetro() {
        return 2 * (comprimento + largura);
    }

    @Override
    public String toString() {
        return String.format("Retângulo{comprimento=%.2f, largura=%.2f, área=%.2f, perímetro=%.2f}",
                comprimento, largura, calcularArea(), calcularPerimetro());
    }

    // --- Auxiliar ---
    private void validarMedida(double valor, String campo) {
        if (valor < 0) {
            throw new IllegalArgumentException("A " + campo + " não pode ser negativa.");
        }
    }
}
