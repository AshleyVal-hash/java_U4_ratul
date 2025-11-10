
package EjerciciosDocs;

import java.util.Random;

/**
 *
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Calcular el promedio de 50 valores almacenados en un vector.
 *         Determinar además cuantos son mayores que el promedio, imprimir el
 *         promedio, el número de datos mayores que el promedio y una lista de
 *         valores mayores que el promedio.
 */
public class ej1_promedio {

    public static void main(String[] args) {
        int[] nums = new int[50];
        Random r = new Random();
        float promedio, suma = 0;
        int mayores = 0;

        for (int i = 0; i < nums.length; i++) {
            nums[i] = r.nextInt(40) + 61;
            suma += nums[i];
        }

        promedio = suma / nums.length;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > promedio) {
                System.out.println("Numero en posición "+i+": "+nums[i]);
                mayores++;
            }
        }

        System.out.println("Promedio: "+promedio+"\nValores mayores que el promedio: "+mayores);
    }
}
