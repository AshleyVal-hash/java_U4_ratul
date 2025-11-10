package clasesPropias;

/**
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 * 
 *         SOLO FUNCIONA PARA VALORES NO MAYORES A 5 DIGITOS
 */

public class printArray2D {

    /**
     * <p>Impresor de matriz
     * <p>Solo funcional para digitos de no mas de 5 dígitos
     * <p>No util para matrices muy grandes
     * 
     * @param x The {@code int[][]} to be printed
     * 
     */

    public void printArray(int[][] matriz) {

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (j == 0) {
                    System.out.print("|");
                }
                System.out.printf("%5s |", matriz[i][j]);
            }
            System.out.print("\n\n");
        }
    }

}
