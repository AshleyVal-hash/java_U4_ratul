package EjerciciosDocs;

/**
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Elaborar un programa que escriba el numero del renglón cuya suma sea
 *         mayor que los demás renglones. Suponga que todos los renglones suman
 *         diferente cantidad.
 */
public class ej21_sumaArray {
    public static void main(String[] args) {
        int[][] matriz = {

                /* posicion 0 -> */ { 1, 2, 3, 4, 5, 6, 20 }, // suma = 41
                /* posicion 1 -> */ { 4, 5, 6, 7, 8 }, // suma = 30
                /* poscion 2 -> */{ 7, 8, 9 } // suma = 24
        };

        int maxSuma = Integer.MIN_VALUE;
        int suma = 0;
        int mayor = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                suma += matriz[i][j];
            }
            if (maxSuma < suma) {
                maxSuma = suma;
                mayor = i;
            }
            suma = 0;
        }

        System.out.printf("La posición de mayor valor en su suma es: %d\n" +
                "Sumando en total: %d", mayor, maxSuma);

    }

}
