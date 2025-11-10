package EjerciciosDocs;
/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Se tienen almacenados en la memoria dos vectores M y N de cien elementos cada uno. Hacer un programa que
escriba la palabra “Iguales” si ambos vectores son iguales y “Diferentes” si no lo son.
Serán iguales cuando en la misma posición de ambos vectores se tenga el mismo valor para todos los elementos.

 */
public class ej7_igualesDif {
    public static void main(String[] args) {
        int[] M = new int[100];
        int[] N = new int[100];
        boolean iguales = true;

        // Llenar los vectores M y N con valores aleatorios
        for (int i = 0; i < M.length; i++) {
            M[i] = (int) (Math.random() * 100);
            N[i] = (int) (Math.random() * 100);
        }

        // Comparar los vectores
        for (int i = 0; i < M.length; i++) {
            if (M[i] != N[i]) {
                iguales = false;
                break;
            }
        }

        for (int i = 0; i < N.length; i++) {
            System.out.println("Posicion "+ i + " de N: " + N[i] + " ");
            System.out.println("Posicion "+ i + " de M: " + M[i] + " ");
        }

        if (iguales) {
            System.out.println("Iguales");
        } else {
            System.out.println("Diferentes");
        }
    }
}
