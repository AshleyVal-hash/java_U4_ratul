package EjerciciosDocs;
/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Se tiene el vector A con 100 elementos almacenados. Elabore un programa que escriba “SI” si el vector esta
ordenado ascendentemente o “NO” si el vector no esta ordenado

 */
public class ej8_ordenadoNoordenado {
    public static void main(String[] args) {
        int[] A = new int[100];
        // Llenar el vector A con valores aleatorios
        for (int i = 0; i < A.length; i++) {
            A[i] = (int) (Math.random() * 100);
        }

        // Verificar si el vector está ordenado
        boolean ordenado = true;
        for (int i = 1; i < A.length; i++) {
            if (A[i] < A[i - 1]) {
                ordenado = false;
                break;
            }
        }

            System.out.println("\n\nA continuación se muestran los valores del vector A:");
        for (int i = 0; i < A.length; i++) {
            System.out.println(A[i] + " "); 
        }

        if (ordenado) {
            System.out.println("SI ESTA ORDENADO");
        } else {
            System.out.println("NO ESTA ORDENADO");
        }

    
    }
}
