package EjerciciosDocs;

import java.util.Random;

/**
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Elaborar un programa que llene una matriz de 8 * 8, que almacene la
 *         suma de los renglones y la suma de las columnas en un vector.
 *         Imprimir el vector resultante.
 */
public class ej19_sumaFilaColumna {
    public static void main(String[] args) {
        int[][] matriz = new int[8][8];

        // sumaFC :
        // 0 -> renglones
        // 1 -> columnas
        int[] sumaFC = new int[2];
        int renglon = 0, columna = 0;
        Random r = new Random();

        // llenado de la matriz xd
        //impresion de matriz e impresion de sumas individuales de cada fila y columna
        System.out.println("Matriz: ");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = r.nextInt(10) + 1;

                if (j == 0) {
                    System.out.print("|");
                }
            
                System.out.printf("%3d |", matriz[i][j]);
            }
            System.out.print("\n\n");
        }

        // suma filas y columnas
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                // sumado de renglones 0,0; 0,1; 0,2...
                sumaFC[0] += matriz[i][j];
                renglon += matriz[i][j];
                // sumado de columnas 0,0; 1,0; 2,0...
                sumaFC[1] += matriz[j][i];
                columna += matriz[j][i];
            }

            // impresion de la suma de cada fila y columna
            System.out.printf("\nSuma de renglón %d: %d\n" +
                    "Suma de columna %d: %d\n", i, renglon, i, columna);
            renglon = 0;
            columna = 0;
        }

        // imprime resultados
        System.out.printf("\n\nSuma de todos los renglones: %d\n" +
                "Suma de todas las columnas: %d\n", sumaFC[0], sumaFC[1]);
    }
}
