package EjerciciosDocs;

import java.util.Random;

import clasesPropias.printArray2D;

/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 *  Elaborar un programa que llene una matriz de 7 * 7. Calcular la suma de cada renglón y almacenarla 
 * en un vector, la suma de cada columna y almacenarla en otro vector.
 */
public class ej14_sumRenCol {
    public static void main(String[] args) {
        int[][] matriz = new int[7][7];
        int[] renglon = new int[7];
        int[] columna = new int[7];
        int sumR = 0, sumC = 0;
        Random r = new Random();
        printArray2D imp = new printArray2D();
        //llenado de matriz
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = r.nextInt(10) + 1;
            }
        }

        for (int i = 0; i < columna.length; i++) {
            for (int j = 0; j < columna.length; j++) {
                sumR += matriz[i][j];
                sumC += matriz[j][i];
            }
            renglon[i] = sumR;
            columna[i] = sumC;
            sumC = 0;
            sumR = 0;
        }

        System.out.println("Las sumas del renglon ");
        for (int i = 0; i < columna.length; i++) {
            System.out.println((i + 1)+ ": " + renglon[i]);
        }

        System.out.println("\nLas sumas de la columna ");

        for (int i = 0; i < columna.length; i++) {
            System.out.println((i + 1) + ": " + columna[i]);
        }

        System.out.println("\nMatriz completa: ");
        imp.printArray(matriz);

    }
}
