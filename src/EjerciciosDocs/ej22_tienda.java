package EjerciciosDocs;

import java.util.Random;

/**
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         El dueño de una cadena de tiendas de artículos deportivos desea
 *         controlar sus ventas por medio de una
 *         computadora . Los datos de entrada son :
 *         a) El numero de la tienda (1 a 50)
 *         b) Un numero que indica el deporte del articulo (1 a 20)
 *         c) El costo del articulo.
 *         Elaborar un programa que escriba al final del día lo siguiente
 *         1. Las ventas totales en el día para cada tienda
 *         2.Las ventas totales para cada uno de los deportes.
 *         3. Las ventas totales de todas las tiendas.
 * 
 */
public class ej22_tienda {
    public static void main(String[] args) {
        double[] tienda = new double[50];
        double[] deporte = new double[20];
        double costo = 0, ventasT = 0;
        ;
        int indexT, indexD;
        Random ran = new Random();

    

        for (int j = 0; j < 100; j++) {
            // simulación de inserción de ventas;
            indexT = ran.nextInt(49);
            indexD = ran.nextInt(19);
            costo = ran.nextDouble(1000);
            ventasT += costo;
            tienda[indexT] += costo;
            deporte[indexD] += costo;
        }
        // impresión de tiendas
        System.out.println(
                "\n-------------------------------------------------------VENTAS EN CADA TIENDA--------------------------------------------\n");
        for (int i = 0; i < tienda.length; i++) {
            System.out.printf("\n-----Tienda %d-----\n" +
                    "Ventas en tienda %d: $%.2f$" +
                    "\n-----------------------------------------------------------------------------------------------\n",
                    (i + 1), (i + 1), tienda[i]);
        }

        // impresion de deportes
        System.out.println(
                "\n\n-------------------------------------------------------VENTAS POR DEPORTE--------------------------------------------\n");

        for (int i = 0; i < deporte.length; i++) {
        System.out.printf("\n-----Deporte %d-----\n" +
                    "Ventas del deporte %d: $%.2f" +
                    "\n-------------------------------------------------------------------------------------------------\n",
                   (i + 1), (i + 1), deporte[i]);
        } 

        System.out.printf("\n------VENTAS TOTALES:-------\n"+
        "Ventas en todas las tiendas: $%.2f\n\n"+
        "--------------------------------------", ventasT);
    }
}
