package EjerciciosDocs;

import java.util.Random;

import clasesPropias.printArray2D;

/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Elaborar un programa que llene una matriz de 10 * 10 y determine la posición [renglon ,columna] del 
 * numero mayor almacenado en la matriz. Los números son diferentes.
 */
public class ej13_mayorMatriz {
    public static void main(String[] args) {
        int[][] matriz = new int[10][10];
        int mayor = Integer.MIN_VALUE;
        printArray2D imp = new printArray2D();
        Random r = new Random(123);

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = r.nextInt(100) + 1;
                if (matriz[i][j] > mayor) {
                    mayor = matriz[i][j];
                }
            }
        }

        System.out.printf("El número mayor de la matriz es: %d\n"+
        "Se encuentra en la(s) posicion(es) (de matriz): \n", mayor);
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == mayor) {
                    System.out.printf("Renglón: %d , Columna: %d\n", i , j );
                }
            }
        }
        System.out.println("Matriz completa:");
        imp.printArray(matriz);



    }
}
