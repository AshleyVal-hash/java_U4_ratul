package EjerciciosDocs;
/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Diseñe un algoritmo que almacene en un vector llamado FIB[100] los 100 primeros números de la serie
 *  fibonacci.
 */
public class ej11_fibo100 {
     public static void main(String[] args) {
        long[] fibo = new long[100];
        fibo[0] = 0;
        long a = 0;
        long b = 1;
        System.out.printf("Numero 0 de la serie: %d\n", fibo[0]);
        for (int i = 1; i < fibo.length; i++) {
            fibo[i] = a + b;
            a = b;
            b = fibo[i];

            System.out.printf("Numero %d de la serie: %d\n", i, fibo[i]);

        }
     }
}
