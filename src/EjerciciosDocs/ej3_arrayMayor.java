package EjerciciosDocs;

import java.util.Random;

/**
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Llenar un vector de 20 elementos, imprimir la posición y el valor del
 *         elemento mayor almacenado en el vector. Suponga que todos los
 *         elementos del vector son diferentes.
 */
public class ej3_arrayMayor {
    public static void main(String[] args) {
        int[] mayor = new int[20];
        int mayorn = Integer.MIN_VALUE, posMay = 0;
        Random r = new Random();

        for (int i = 0; i < mayor.length; i++) {
            mayor[i] = r.nextInt(100) + 1;
            System.out.println("Array en posición " + i + ": " + mayor[i]);
        }

        for (int i = 0; i < mayor.length; i++) {
            if (mayor[i] >= mayorn) {
                mayorn = mayor[i];
                posMay = i;
            }
        }

        System.out.println("Mayor valor = " + mayorn);
        System.out.println("En posición: " + posMay);
    }
}
