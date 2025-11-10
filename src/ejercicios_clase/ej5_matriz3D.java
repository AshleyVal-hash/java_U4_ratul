package ejercicios_clase;
/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 */
public class ej5_matriz3D {
    public static void main(String[] args) {
        // Declaración de una matriz 3D
        int[][][] matriz3D = new int[3][4][2];

        // Llenado de la matriz 3D con valores
        int valor = 1;
        for (int i = 0; i < matriz3D.length; i++) {
            for (int j = 0; j < matriz3D[i].length; j++) {
                for (int k = 0; k < matriz3D[i][j].length; k++) {
                    matriz3D[i][j][k] = valor++;
                }
            }
        }

        // Impresión de la matriz 3D
        for (int i = 0; i < matriz3D.length; i++) {
            System.out.println("Capa " + (i + 1) + ":");
            for (int j = 0; j < matriz3D[i].length; j++) {
                System.out.println(" Fila " + (j + 1) + ":");
                for (int k = 0; k < matriz3D[i][j].length; k++) {
                    System.out.println("  Columna " + (k + 1) + ": " + matriz3D[i][j][k]);
                }
                System.out.println();
            }
            System.out.println();
        }



        System.out.println(matriz3D[1][0][0]);
    }
}
