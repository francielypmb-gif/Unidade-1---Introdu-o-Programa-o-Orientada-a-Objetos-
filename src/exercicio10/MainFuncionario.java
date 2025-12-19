
package exercicio10;

public class MainFuncionario {
    public static void main(String[] args) {
        Funcionario f = new Funcionario("Ana Souza", "Analista", 4500.00);
        System.out.println(f);

        // Calcula sem aplicar
        double novo = f.calcularAumento(10); // 10%
        System.out.println(String.format("Novo salário (10%%): R$ %.2f", novo));

        // Aplica aumento
        f.aplicarAumento(10);
        System.out.println("Após aumento: " + f);

        // Troca de cargo (opcional)
        f.setCargo("Analista Sênior");
        System.out.println("Atualizado: " + f);
    }
}