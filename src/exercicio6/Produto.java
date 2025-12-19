
package exercicio6;

/**
 * Exercício 6 - Classe Produto
 * Cenário: sistema de e-commerce.
 * Atributos: nome e preço.
 * Método: aplicarDesconto(percentual) - calcula preço com desconto.
 * Validações: nome não vazio; preço >= 0; percentual entre 0 e 100.
 */
public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        setNome(nome);
        setPreco(preco);
    }

    // Getters
    public String getNome() { return nome; }
    public double getPreco() { return preco; }

    // Setters com validações
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio ou nulo.");
        }
        this.nome = nome.trim();
    }

    public void setPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
        this.preco = preco;
    }

    /**
     * Aplica um desconto percentual e retorna o novo preço.
     * @param percentual valor entre 0 e 100 (ex.: 10 significa 10% de desconto)
     * @return novo preço com desconto aplicado
     * @throws IllegalArgumentException se o percentual for fora do intervalo [0, 100]
     */
    public double aplicarDesconto(double percentual) {
        validarPercentual(percentual);
        double fator = 1.0 - (percentual / 100.0);
        return preco * fator;
    }

    /**
     * Aplica o desconto e atualiza o preço do produto (opcional, útil para carrinho).
     * @param percentual valor entre 0 e 100
     */
    public void aplicarDescontoNoPreco(double percentual) {
        double novoPreco = aplicarDesconto(percentual);
        this.preco = novoPreco;
    }

    @Override
    public String toString() {
        return String.format("Produto{nome='%s', preço=%.2f}", nome, preco);
    }

    // --- Auxiliares ---
    private void validarPercentual(double percentual) {
        if (percentual < 0 || percentual > 100) {
            throw new IllegalArgumentException("Percentual de desconto deve estar entre 0 e 100.");
        }
    }
}
