/*
7. Crie a classe Livro com titulo e disponivel. Implemente emprestar() e devolver().
*/
package exercicio07;

public class Exercicio07 {
    public static void main(String[] args) {
        Livro livro = new Livro();
        livro.titulo = "Java Básico";

        System.out.println("Disponível: " + livro.disponivel);
        livro.emprestar();
        System.out.println("Após emprestar: " + livro.disponivel);
        livro.devolver();
        System.out.println("Após devolver: " + livro.disponivel);
    }
}
