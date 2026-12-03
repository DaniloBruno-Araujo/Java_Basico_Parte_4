/*
1. Crie a classe Pessoa com nome e idade. Instancie duas pessoas e exiba os dados.
*/
package exercicio01;

public class Exercicio01 {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        p1.nome = "Ana";
        p1.idade = 22;

        Pessoa p2 = new Pessoa();
        p2.nome = "Bruno";
        p2.idade = 25;

        System.out.println(p1.nome + " - " + p1.idade + " anos");
        System.out.println(p2.nome + " - " + p2.idade + " anos");
    }
}
