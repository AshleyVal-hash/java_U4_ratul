package ejercicios_clase;

import java.util.Random;

/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * LLenado de matriz
 */
public class ej4_matriz {
    public static void main(String[] args) {
        Random rn = new Random();
        int[][] matriz = new int[10][10];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = rn.nextInt(10) + 1;
                System.out.printf("|  %5d  |", matriz[i][j]);
            }
            
            System.out.println("\n");

        }
    }
}
