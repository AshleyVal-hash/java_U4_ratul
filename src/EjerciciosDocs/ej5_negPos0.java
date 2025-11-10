package EjerciciosDocs;
/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Almacenar 300 números en un vector, imprimir cuantos son ceros, cuantos son negativos, cuantos positivos. Imprimir además la suma de los negativos y la suma de los positivos. 
 */

import java.util.Random;

public class ej5_negPos0 {

    public static void main(String[] args) {
            int[] arr1 = new int[300];
            int[] arrNeg = new int[300];
            int[] arrPos = new int[300];
    int[] sumArr1 = new int[300];
    Random r = new Random();
    int conPos = 0, conNeg = 0, con0 = 0;

    for (int i = 0; i < sumArr1.length; i++) {
        arr1[i] = -10 + r.nextInt(20);

        System.out.printf("Array original en posicion %d: %d\n", i, arr1[i]);
        if (arr1[i] > 0) {
            conPos++;
            arrPos[i] = arr1[i];
        }else if(arr1[i] == 0){
            con0++;
        }else{
            conNeg++;
            arrNeg[i] = arr1[i];
        }
    }

    for (int i = 0; i < sumArr1.length; i++) {
        sumArr1[i] = arrPos[i] + arrNeg[i];
        System.out.printf("Suma de - y + en posicion %d: %d\n", i, sumArr1[i]);

    }

    System.out.printf("Cantidad de numeros positivos: %d\nCantidad de numeros negativos: %d\nCantidad de ceros: %d",conPos,conNeg,con0);



    }

}
