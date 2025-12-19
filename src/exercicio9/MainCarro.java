
package exercicio9;

public class MainCarro {
    public static void main(String[] args) {
        Carro carro = new Carro("Toyota", "Corolla", 2020);
        System.out.println(carro);

        carro.ligar();
        carro.acelerar(30);
        carro.acelerar(50);
        carro.frear(40);
        carro.desligar();     // não desliga se ainda estiver em movimento
        carro.frear(40);      // zera a velocidade
        carro.desligar();     // agora desliga
        System.out.println(carro);
    }
}