package EjerciciosDocs;

import java.util.Random;

import clasesPropias.printArray2D;

/**
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Elaborar un programa que llene una matriz de 20 * 20. Sumar las
 *         columnas e imprimir que columna tuvo
 *         la máxima suma y la suma de esa columna.
 */
public class ej15_sumaCols {
    public static void main(String[] args) {
        int[][] matriz = new int[20][20];
        int max = Integer.MIN_VALUE, maxPos = 0, suma = 0;
        Random r = new Random();
        printArray2D impresor = new printArray2D();

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[j][i] = r.nextInt(10) + 1;
                suma += matriz[j][i];
            }
            if (suma > max) {
                max = suma;
                maxPos = i;
            }
            suma = 0;
        }

        System.out.println("Matriz completa: ");
        impresor.printArray(matriz);

        System.out.printf("\n\nLa columna de mayor suma es la de la posición (de matriz): %d\n" +
                "Con una suma de: %d\n", maxPos, max);
    }
}
