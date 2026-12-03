/*
10. Crie um enum Turno com MANHA, TARDE e NOITE e percorra values().
*/
package exercicio10;

public class Exercicio10 {
    public static void main(String[] args) {
        for (Turno turno : Turno.values()) {
            System.out.println(turno);
        }
    }
}
