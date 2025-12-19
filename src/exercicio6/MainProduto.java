
package exercicio6;

public class MainProduto {
    public static void main(String[] args) {
        // Criando produtos do e-commerce
        Produto p1 = new Produto("Notebook", 3500.00);
        Produto p2 = new Produto("Headset", 250.00);

        // Exibindo dados
        System.out.println(p1);
        System.out.println(p2);

        // Calculando desconto sem alterar o preço original
        double precoComDesconto = p1.aplicarDesconto(10); // 10%
        System.out.printf("%nPreço do %s com 10%% de desconto: R$ %.2f%n",
                p1.getNome(), precoComDesconto);

        // Aplicando desconto e atualizando o preço
        p2.aplicarDescontoNoPreco(20); // 20%
        System.out.printf("Preço atualizado do %s após 20%% de desconto: R$ %.2f%n",
                p2.getNome(), p2.getPreco());

        // Testando validações
        try {
            Produto invalido = new Produto("Câmera", -100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("\nEntrada inválida (preço): " + e.getMessage());
        }

        try {
            p1.aplicarDesconto(150); // inválido
        } catch (IllegalArgumentException e) {
            System.out.println("Entrada inválida (percentual): " + e.getMessage());
        }
    }
}
