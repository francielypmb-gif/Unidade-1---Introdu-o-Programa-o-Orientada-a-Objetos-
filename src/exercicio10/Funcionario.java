
package exercicio10;

public class Funcionario {
    private String nome;
    private String cargo;
    private double salario;

    public Funcionario(String nome, String cargo, double salario) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido.");
        }
        if (cargo == null || cargo.isBlank()) {
            throw new IllegalArgumentException("Cargo inválido.");
        }
        if (salario < 0) {
            throw new IllegalArgumentException("Salário não pode ser negativo.");
        }
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }

    /** Calcula o novo salário após aplicar o aumento percentual (sem alterar o atual) */
    public double calcularAumento(double percentual) {
        if (percentual < 0) {
            throw new IllegalArgumentException("Percentual não pode ser negativo.");
        }
        return salario * (1 + percentual / 100.0);
    }

    /** Aplica o aumento e atualiza o salário */
    public void aplicarAumento(double percentual) {
        this.salario = calcularAumento(percentual);
    }

    public String getNome() { return nome; }
    public String getCargo() { return cargo; }
    public double getSalario() { return salario; }

    public void setCargo(String cargo) {
        if (cargo == null || cargo.isBlank()) {
            throw new IllegalArgumentException("Cargo inválido.");
        }
        this.cargo = cargo;
    }

    public void setSalario(double salario) {
        if (salario < 0) {
            throw new IllegalArgumentException("Salário não pode ser negativo.");
        }
        this.salario = salario;
    }

    @Override
    public String toString() {
        return String.format("Funcionario{nome='%s', cargo='%s', salario=R$ %.2f}",
                nome, cargo, salario);
    }
}
