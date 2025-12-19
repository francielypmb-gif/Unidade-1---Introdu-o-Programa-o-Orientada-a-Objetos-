
package exercicio5;

/**
 * Exercício 5 - Classe Animal
 * Cenário: aplicativo para zoológico.
 * Atributos: nome, tipoAlimentacao (ex.: "Carnívoro", "Herbívoro", "Onívoro").
 * Método: emitirSom() - retorna um som característico do animal (simples e ilustrativo).
 * Validações: nome não vazio; tipo de alimentação entre valores permitidos.
 */
public class Animal {
    private String nome;
    private String tipoAlimentacao; // "Carnívoro", "Herbívoro", "Onívoro"

    // Lista simples de valores permitidos (poderia ser um enum em versão mais avançada)
    private static final String[] TIPOS_VALIDOS = {"Carnívoro", "Herbívoro", "Onívoro"};

    public Animal(String nome, String tipoAlimentacao) {
        setNome(nome);
        setTipoAlimentacao(tipoAlimentacao);
    }

    // Getters
    public String getNome() { return nome; }
    public String getTipoAlimentacao() { return tipoAlimentacao; }

    // Setters com validações
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio ou nulo.");
        }
        this.nome = nome.trim();
    }

    public void setTipoAlimentacao(String tipoAlimentacao) {
        if (tipoAlimentacao == null || tipoAlimentacao.trim().isEmpty()) {
            throw new IllegalArgumentException("O tipo de alimentação não pode ser vazio ou nulo.");
        }
        String valor = tipoAlimentacao.trim();
        if (!isTipoValido(valor)) {
            throw new IllegalArgumentException(
                "Tipo de alimentação inválido. Use: Carnívoro, Herbívoro ou Onívoro."
            );
        }
        this.tipoAlimentacao = valor;
    }

    /**
     * Método que retorna um som característico simples, ilustrativo.
     * Em uma versão mais completa, poderíamos ter subclasses como Leao, Elefante etc.
     */
    public String emitirSom() {
        // mapeamento simples por nome (apenas para fins didáticos)
        String n = nome.toLowerCase();
        if (n.contains("leão") || n.contains("leao")) return "Rooooar!";
        if (n.contains("cachorro")) return "Au au!";
        if (n.contains("gato")) return "Miau!";
        if (n.contains("vaca")) return "Muu!";
        if (n.contains("pássaro") || n.contains("passaro")) return "Piu piu!";
        // som genérico
        return "Som de animal!";
    }

    @Override
    public String toString() {
        return String.format("Animal{nome='%s', tipoAlimentacao='%s'}", nome, tipoAlimentacao);
    }

    // --- Auxiliares ---
    private boolean isTipoValido(String tipo) {
        for (String t : TIPOS_VALIDOS) {
            if (t.equalsIgnoreCase(tipo)) return true;
        }
        return false;
    }
}
