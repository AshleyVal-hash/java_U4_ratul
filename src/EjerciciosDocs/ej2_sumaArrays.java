package EjerciciosDocs;

import java.util.Random;

/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 *  Llenar dos vectores A y B de 45 elementos cada uno, sumar el elemento uno del vector A con el elemento uno del vector B y así sucesivamente hasta 45, almacenar el resultado en un vector C, e imprimir el vector resultante. 
 */

public class ej2_sumaArrays {
    public static void main(String[] args) {
        int[] a = new int[45];
        int[] b = new int[45];
        int[] c = new int[45];
               Random r1 = new Random();
                Random r2 = new Random();
                       
        for (int i = 0; i < c.length; i++) {
            a[i] = r1.nextInt(60) + 40;
            b[i] = r2.nextInt(60) + 40;

            System.out.println("Posicion "+i+" en array A: "+a[i]);
                        System.out.println("Posicion "+i+" en array B: "+b[i]);

            c[i] = a[i] + b[i];

        }

        for (int i = 0; i < c.length; i++) {
            System.out.println("Suma de A y B en posición "+i+": "+c[i]);
        }


    }
}
