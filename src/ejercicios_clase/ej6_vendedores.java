package ejercicios_clase;

import java.util.Random;

/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Enunciado del problema
Ventas de una empresa con múltiples vendedores y sucursales
Una empresa desea registrar las ventas trimestrales de sus vendedores en distintas sucursales.
Se tiene la siguiente información:
•	Hay 4 vendedores.
•	La empresa tiene 3 sucursales (numeradas del 1 al 3).
•	Cada año se divide en 4 trimestres (T1, T2, T3, T4).
El programa debe:
1.	Almacenar las ventas en un arreglo tridimensional ventas[vendedor][sucursal][trimestre].
o	Las ventas pueden ser generadas aleatoriamente entre 10,000 y 100,000.
2.	Mostrar todas las ventas organizadas por vendedor y sucursal.
3.	Calcular y mostrar:
o	🔹 Las ventas totales por vendedor (sumando todas las sucursales y trimestres).
o	🔹 Las ventas totales por sucursal (sumando todos los vendedores y trimestres).
o	🔹 Las ventas totales de toda la empresa.
4.	Mostrar qué vendedor tuvo la mayor venta individual y en qué sucursal y trimestre ocurrió
 */
public class ej6_vendedores {
    public static void main(String[] args) {
        double[][][] ventas = new double[4][3][4]; // [vendedores][sucursal][trimestres]
        String[] nombresVendedores = {"Juan", "Pepe", "Toño", "Luis"};
        double[] totalVendedor = new double[4];
        double[] totalSucursal = new double[3];
        double totalEmpresa = 0;
        double mayorVenta = Double.MIN_VALUE;
        int vendedorMayorVenta = -1;
        int sucursalMayorVenta = -1;
        int trimestreMayorVenta = -1;
        Random rand = new Random();

        // Generar ventas aleatorias
        for (int i = 0; i < 100; i++) {
           totalEmpresa += ventas[rand.nextInt(4)][rand.nextInt(3)][rand.nextInt(4)] = 10000 + (90000 * rand.nextDouble());
        }
        // Mostrar ventas organizadas por vendedor y sucursal
        for (int i = 0; i < ventas.length; i++) {
            System.out.println("Vendedor " + (i + 1) + ": " + nombresVendedores[i]);
            for (int j = 0; j < ventas[i].length; j++) {
                System.out.println("  Sucursal " + (j + 1) + ":");
                for (int k = 0; k < ventas[i][j].length; k++) {
                    System.out.printf("    Trimestre T%d: $%.2f%n", (k + 1), ventas[i][j][k]);
                    totalVendedor[i] += ventas[i][j][k];
                    totalSucursal[j] += ventas[i][j][k];
                    if (ventas[i][j][k] > mayorVenta) {
                        mayorVenta = ventas[i][j][k];
                        vendedorMayorVenta = i;
                        sucursalMayorVenta = j;
                        trimestreMayorVenta = k;
                    }
                }
            }
            System.out.println("\n\n");
        }

        // Mostrar totales
        System.out.println("Total Ventas por Vendedor:");
        for (int i = 0; i < totalVendedor.length; i++) {
            System.out.printf("  %s: $%.2f%n", nombresVendedores[i], totalVendedor[i]);
        }

        System.out.println("\nTotal Ventas por Sucursal:");
        for (int i = 0; i < totalSucursal.length; i++) {
            System.out.printf("  Sucursal %d: $%.2f%n", (i + 1), totalSucursal[i]);
        }

        System.out.printf("\nTotal Ventas de la Empresa: $%.2f%n", totalEmpresa);

        System.out.printf("\nMayor Venta Individual: $%.2f por %s en Sucursal %d durante Trimestre T%d%n",
                mayorVenta,
                nombresVendedores[vendedorMayorVenta],
                (sucursalMayorVenta + 1),
                (trimestreMayorVenta + 1));
    }
}
