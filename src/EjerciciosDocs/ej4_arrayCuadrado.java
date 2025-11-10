package EjerciciosDocs;

import java.util.Random;

/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Almacenar 500 números en un vector, elevar al cuadrado cada valor almacenado en el vector, almacenar el resultado en otro vector. Imprimir el vector original y el vector resultante. 
 */
public class ej4_arrayCuadrado {
    public static void main(String[] args) {
        int[] rango = new int[500];
        int[] dominio = new int[500];
        Random r = new Random();

        System.out.println("-----------------------Aplicación de funcion f(x) = x^2---------------");

        for (int i = 0; i < dominio.length; i++) {
            dominio[i] = -50 + r.nextInt(100) + 1;

            while(dominio[i] == 0){
                dominio[i] = -50 + r.nextInt(100) + 1; 
            }

            
            
            rango[i] = (int) Math.pow(dominio[i], 2);

            System.out.println("("+dominio[i]+")^2 = "+rango[i]);
        }
    }
}
