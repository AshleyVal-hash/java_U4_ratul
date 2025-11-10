package EjerciciosDocs;

import java.util.Random;

/**
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Elaborar un programa que llene una matriz de 5 * 6 y que imprima
 *         cuantos de los números almacenados son ceros, cuantos son positivos y
 *         cuantos son negativos.
 */
public class ej20_0PosNegMatriz {
    public static void main(String[] args) {
        int[][] matriz = new int[5][6];
        int pos = 0, neg = 0, cero = 0;
        Random ran = new Random();

        // llenado exclusivamente
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = ran.nextInt(10) - 5;
            }
        }

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] < 0) {
                    neg++;
                } else if (matriz[i][j] > 0) {
                    pos++;
                } else {
                    cero++;
                }
            }
        }

        System.out.printf("--------ANALISIS DE LA MATRIZ------------\n"+
        "Cantidad de números negativos: %d\n"+
        "Cantidad de números positivos: %d\n"+
        "Cantidad de ceros: %d\n"+
    "-------------------------------------------\n", pos, neg, cero);
    }
}
