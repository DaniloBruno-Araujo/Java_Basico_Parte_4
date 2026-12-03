/*
7. Crie a classe Livro com titulo e disponivel. Implemente emprestar() e devolver().
*/
package exercicio07;

public class Livro {
    String titulo;
    boolean disponivel = true;

    void emprestar() {
        if (disponivel) {
            disponivel = false;
        }
    }

    void devolver() {
        disponivel = true;
    }
}
