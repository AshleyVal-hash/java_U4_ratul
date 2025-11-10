package EjerciciosDocs;
import clasesPropias.printArray2D;
/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Elaborar un programa que llene una matriz de 10 * 10 y que almacene en la diagonal principal unos y 
 * en las
 *  demás posiciones ceros.
 */

public class ej17_unosCeros {
    public static void main(String[] args) {
        int[][] matriz = new int[10][10];
        printArray2D impresor = new printArray2D();

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (i == j) {
                    matriz[i][j] = 1;
                }else{
                    matriz[i][j] = 0;
                }
            }
        }

        System.out.println("Valores en diagonal principal: 1\n"
        +"Valores en las demás posiciones: 0");
        System.out.println("Matriz completa: ");
        impresor.printArray(matriz);

    }
}
