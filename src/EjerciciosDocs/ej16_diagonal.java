package EjerciciosDocs;

import java.util.Random;
import clasesPropias.printArray2D;

/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Elaborar un programa que llene una matriz de 5 * 5 y que almacene la diagonal principal en un vector. Imprimir
 *  el vector resultante.
 */
public class ej16_diagonal {
     public static void main(String[] args) {
        int[][] matriz = new int[5][5];
        int[] array = new int[5];
        Random r = new Random();
        printArray2D impresor = new printArray2D();
        
        System.out.println("Diagonal principal: ");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < array.length; j++) {
                matriz[i][j] = r.nextInt(10) + 1;

                if (j == i) {
                    array[i] = matriz[i][j];
           System.out.println("Valor  "+array[i]);
                }
            }
        }

        System.out.println("\n");
        System.out.println("Matriz completa: ");
        impresor.printArray(matriz);
     }
}
