/*
4. Crie a classe Conta com saldo e um método depositar(double valor).
*/
package exercicio04;

public class Exercicio04 {
    public static void main(String[] args) {
        Conta conta = new Conta();
        conta.depositar(250.0);
        conta.depositar(100.0);

        System.out.println("Saldo: R$ " + conta.saldo);
    }
}
