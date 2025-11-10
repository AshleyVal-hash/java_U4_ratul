package EjerciciosDocs;

import java.util.Random;
import clasesPropias.printArray2D;

/**
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Elaborar un programa que llene una matriz de 6 * 8 y que almacene
 *         toda la matriz en un vector.
 *         Imprimir el vector resultante.
 */
public class ej18_matrizToArray {
    public static void main(String[] args) {
        int[][] matriz = new int[6][8];
        int[] array;
        int dimension, contador = 0;
        Random r = new Random();

        dimension = matriz.length * matriz[0].length;

        array = new int[dimension];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = r.nextInt(100);
                array[contador] = matriz[i][j];
                contador++;
            }
        }

        printArray2D impresor = new printArray2D();
        System.out.println("Matriz original: ");
        impresor.printArray(matriz);


        System.out.println("\n\nArray convertido: ");
        for (int i = 0; i < array.length; i++) {
            System.out.printf("Array en posicion %d: %d\n", i, array[i]);
        }

    }
}
