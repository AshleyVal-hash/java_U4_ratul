package ejercicios_clase;

import java.util.Random;

/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Definicion, llenado e impresion de array
 */
public class ej1_arrays {
    public static void main(String[] args) {
        Random r = new Random();
        int[] arr = new int[10];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt(40) + 61;
            System.out.println("Posición "+(i + 1)+": "+ arr[i]);
            
        }
    }
}
