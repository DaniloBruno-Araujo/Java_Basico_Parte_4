/*
8. Crie uma classe Curso com construtor que receba nome e carga horaria.
*/
package exercicio08;

public class Exercicio08 {
    public static void main(String[] args) {
        Curso curso = new Curso("Programação Orientada a Objetos", 60);
        System.out.println(curso.nome + " - " + curso.cargaHoraria + "h");
    }
}
