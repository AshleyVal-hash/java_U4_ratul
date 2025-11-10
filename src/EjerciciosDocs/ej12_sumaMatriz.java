package EjerciciosDocs;

import java.util.Random;

import clasesPropias.printArray2D;

/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Elaborar un programa que almacene números en una matriz de 5 * 6. Imprimir la suma de los números
 * almacenados en la matriz.
 */
public class ej12_sumaMatriz {
    public static void main(String[] args) {
        int[][] matriz = new int[5][6];
        int suma = 0;
        Random r = new Random();
        printArray2D imp = new printArray2D();

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = r.nextInt(100) + 1;
                suma += matriz[i][j];
            }
        }

        System.out.println("Matriz original: ");
        imp.printArray(matriz);

        System.out.printf("La suma de todos los valores de la matriz es: %d", suma);


    }
}
