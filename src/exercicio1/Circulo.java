
package exercicio1;

public class Circulo {
    private double raio;

    public Circulo(double raio) {
        if (raio < 0) {
            throw new IllegalArgumentException("O raio não pode ser negativo.");
        }
        this.raio = raio;
    }

    public double getRaio() { return raio; }

    public void setRaio(double raio) {
        if (raio < 0) {
            throw new IllegalArgumentException("O raio não pode ser negativo.");
        }
        this.raio = raio;
    }

    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    public double calcularPerimetro() {
        return 2 * Math.PI * raio;
    }

    @Override
    public String toString() {
        return String.format("Círculo{raio=%.2f, área=%.2f, perímetro=%.2f}",
                raio, calcularArea(), calcularPerimetro());
    }
}
