package ejercicios_clase;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 */
public class ej3_JavaList {
      public static void main(String[] args) {
        int[] mayor = new int[20];
        Random r = new Random();

        for (int i = 0; i < mayor.length; i++) {
            mayor[i] = r.nextInt(100) + 1;
            System.out.println("Array en posición " + i + "-> " + mayor[i]);
        }

        int mayorvec = Arrays.stream(mayor).max().getAsInt();
        System.out.println("El valor mayor es: " + mayorvec);

        
        List<Integer> lista = Arrays.asList(34, 82, 59, 73, 15, 64, 94, 25, 77, 88); 
        int mayorL = Collections.max(lista);
        System.out.println("El valor mayor es: " + mayorL);


    }
}
