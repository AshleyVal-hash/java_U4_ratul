package EjerciciosDocs;

import java.util.Random;

/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Almacenar 150 números en un vector, almacenarlos en otro vector en orden inverso al vector original e imprimir el vector resultante.  
 */
public class ej6_inversionArray {
    public static void main(String[] args) {
        int[] arrOrder = new int[150];
        int[] arrInsideOut = new int[150];
        Random r = new Random();
        int j = arrOrder.length - 1;

        for (int i = 0; i < arrInsideOut.length; i++) {
            arrOrder[i] = r.nextInt(100) - 50;
            System.out.printf("ArrOrder en %d: %d\n",i,arrOrder[i]); 
        }

        
        for (int i = 0; i < arrInsideOut.length; i++) {
           arrInsideOut[i] = arrOrder[j];
           j--;
        }

        System.out.println("Array dado vuelta: ");
        for (int i = 0; i < arrInsideOut.length; i++) {
            System.out.printf("ArrInsideOut en posicion %d: %d\n", i, arrInsideOut[i]);
        }

    }
}
