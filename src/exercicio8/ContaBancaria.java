
package exercicio8;

public class ContaBancaria {
    private String numeroConta;
    private double saldo;

    public ContaBancaria(String numeroConta, double saldoInicial) {
        if (numeroConta == null || numeroConta.isBlank()) {
            throw new IllegalArgumentException("Número da conta inválido.");
        }
        this.numeroConta = numeroConta;
        this.saldo = Math.max(0, saldoInicial);
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito deve ser positivo.");
            return;
        }
        saldo += valor;
        System.out.println("Depositado: R$ " + String.format("%.2f", valor));
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque deve ser positivo.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente.");
            return;
        }
        saldo -= valor;
        System.out.println("Sacado: R$ " + String.format("%.2f", valor));
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    @Override
    public String toString() {
        return "ContaBancaria{numeroConta='" + numeroConta + "', saldo=R$ " + String.format("%.2f", saldo) + "}";
    }
}
