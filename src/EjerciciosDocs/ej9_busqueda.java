package EjerciciosDocs;
/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Elaborar un programa que lea un numero cualquiera y lo busque en el vector X, el cual tiene almacenados 80
elementos. Escribir la posición donde se encuentra almacenado el numero en el vector o el mensaje “NO” si no
lo encuentra. Búsqueda secuencial.
 */
public class ej9_busqueda {
    public static void main(String[] args) {
        int[] X = new int[80];
        // Llenar el vector X con valores aleatorios
        for (int i = 0; i < X.length; i++) {
            X[i] = (int) (Math.random() * 100);
        }

        // Leer un número del usuario
        int numeroBuscado = 50; // Simulando la lectura de un número

        // Búsqueda secuencial
        boolean encontrado = false;
        for (int i = 0; i < X.length; i++) {
            if (X[i] == numeroBuscado) {
                System.out.println("Número encontrado en la posición: " + i);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Número NO encontrado");
        }
    }
}
