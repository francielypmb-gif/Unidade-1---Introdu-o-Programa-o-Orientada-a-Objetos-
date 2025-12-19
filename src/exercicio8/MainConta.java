
package exercicio8;

public class MainConta {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("12345-6", 500.0);
        System.out.println(conta);
        conta.depositar(200.0);
        conta.sacar(100.0);
        conta.sacar(700.0); // teste saldo insuficiente
        System.out.println("Saldo final: R$ " + conta.getSaldo());
    }
}