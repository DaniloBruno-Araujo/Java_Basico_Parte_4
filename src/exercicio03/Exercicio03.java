/*
3. Crie a classe Retangulo com largura e altura e um método area().
*/
package exercicio03;

public class Exercicio03 {
    public static void main(String[] args) {
        Retangulo r = new Retangulo();
        r.largura = 5.0;
        r.altura = 3.0;

        System.out.println("Área: " + r.area());
    }
}
