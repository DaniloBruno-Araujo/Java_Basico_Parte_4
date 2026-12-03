/*
6. Crie a classe Aluno com duas notas e método calcularMedia().
*/
package exercicio06;

public class Exercicio06 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nota1 = 8.0;
        aluno.nota2 = 7.5;

        System.out.println("Média: " + aluno.calcularMedia());
    }
}
