/*
9. Crie uma classe Celular com marca e modelo usando this no construtor.
*/
package exercicio09;

public class Exercicio09 {
    public static void main(String[] args) {
        Celular celular = new Celular("Samsung", "Galaxy S24");
        System.out.println(celular.marca + " " + celular.modelo);
    }
}
