package EjerciciosDocs;

import java.util.Random;

/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Elabore un programa que lea dos vectores A y B de 20 elementos cada uno y multiplique el primer elemento de
A con el ultimo elemento de B y luego el segundo elemento de A por el diecinueveavo elemento de B y así
sucesivamente hasta llegar al veinteavo elemento de A por el primer elemento de B. El resultado de la
multiplicación almacenarlo en un vector C.

 */
public class ej10_multArrays {
    public static void main(String[] args) {
        int[] a = new int[20];
        int[] b = new int[20];
        int[] c = new int[20];
        int n = 19;
        Random r = new Random(123);

        for (int i = 0; i < c.length; i++) {
            a[i] = r.nextInt(10);
            b[i] = r.nextInt(10);
        }

        for (int i = 0; i < c.length; i++) {
            c[i] = a[i] * b[n];
            n--;

            System.out.printf("La multiplicación de A y B en sus posiciones inversas es: %d\n", c[i]);
        }

    }
}
