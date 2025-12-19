
package exercicio9;

public class Carro {
    private String marca;
    private String modelo;
    private int ano;
    private boolean ligado;
    private int velocidade; // km/h

    public Carro(String marca, String modelo, int ano) {
        if (marca == null || marca.isBlank() ||
            modelo == null || modelo.isBlank() ||
            ano < 1886) { // 1886 é o ano do primeiro automóvel moderno
            throw new IllegalArgumentException("Dados do carro inválidos.");
        }
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.ligado = false;
        this.velocidade = 0;
    }

    /** Liga o carro */
    public void ligar() {
        if (ligado) {
            System.out.println("O carro já está ligado.");
        } else {
            ligado = true;
            System.out.println("Carro ligado.");
        }
    }

    /** Desliga o carro (apenas se estiver parado) */
    public void desligar() {
        if (!ligado) {
            System.out.println("O carro já está desligado.");
        } else if (velocidade > 0) {
            System.out.println("Não é possível desligar enquanto em movimento.");
        } else {
            ligado = false;
            System.out.println("Carro desligado.");
        }
    }

    /** Acelera aumentando a velocidade (apenas se ligado) */
    public void acelerar(int incremento) {
        if (!ligado) {
            System.out.println("Ligue o carro antes de acelerar.");
            return;
        }
        if (incremento <= 0) {
            System.out.println("Incremento de velocidade deve ser positivo.");
            return;
        }
        velocidade += incremento;
        System.out.println("Acelerou para " + velocidade + " km/h.");
    }

    /** (Opcional) Freia reduzindo a velocidade */
    public void frear(int decremento) {
        if (decremento <= 0) {
            System.out.println("Decremento de velocidade deve ser positivo.");
            return;
        }
        int nova = Math.max(0, velocidade - decremento);
        velocidade = nova;
        System.out.println("Freou para " + velocidade + " km/h.");
    }

    // Getters de leitura
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAno() { return ano; }
    public boolean isLigado() { return ligado; }
    public int getVelocidade() { return velocidade; }

    @Override
    public String toString() {
        return "Carro{" + marca + " " + modelo + " " + ano +
               ", ligado=" + ligado +
               ", velocidade=" + velocidade + " km/h}";
    }
}
