package EjerciciosDocs;

import java.util.Random;


/**
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Se tiene almacenada la matriz M (50,5) la cuál contiene la
 *         información sobre las calificaciones de la materia de Programación
 *         orientada a objetos . Elabore un programa que imprima:
 *         a).- Cantidad de alumnos que aprobaron la materia.
 *         B).- Cantidad de alumnos que tienen derecho a nivelación.
 *         C).- El (o los) numero (s) de control de lo(s) alumno(s) que haya (n)
 *         obtenido la máxima calificación final.
 */
public class ej24_clase {
    public static void main(String[] args) {
        int[][] califs = new int[50][5];
        double[] maximas = new double[50];
        double[][] promedios = new double[50][2];
        int aprob = 0, nivel = 0, x = 0, reprob = 0;
        double suma = 0, max = Double.MIN_VALUE;
        Random numC = new Random();

        for (int i = 0; i < 50; i++) {
            // llenado de numeros de control de los 50 alumnos
            califs[i][0] = numC.nextInt(10000) + 1;
            promedios[i][0] = califs[i][0];

            // System.out.printf("Numeros de control %d: %d\n",i + 1, califs[i][0]);
            for (int j = 1; j < 5; j++) {
                // generado random de las 4 calificaciones de los 50 alumnos
                califs[i][j] = numC.nextInt(50) + 50;

                System.out.printf("\n------------------------------------------------------------\n" +
                        "Calificacion %d de alumno %d: %d\n" +
                        "------------------------------------------------------------\n", j, califs[i][0],
                        califs[i][j]);

            }
            System.out.println("\n");
        }

        // cálculo de promedios de los 50 alumnos
        System.out.println("---------------PROMEDIOS---------------");
        for (int i = 0; i < 50; i++) {
            for (int j = 1; j < 5; j++) {
                suma += califs[i][j];
            }
                promedios[i][1] = suma / 4;

            System.out.printf("------------------------------------------------------------" +
                    "\nPromedio de alumno %.2f: %.2f\n" +
                    "------------------------------------------------------------\n", promedios[i][0], promedios[i][1]);

            // se obtienen la máxima calificación
            if (max < promedios[i][1]) {

                max = promedios[i][1];

            }

            // conteo de aprobados, recuperaciones y reprobados
            if (promedios[i][1] >= 70) {
                aprob++;
            } else if(promedios[i][1] >= 60) {
                nivel++;
            }else{
                reprob++;
            }
            suma = 0;
        }

        // validación de promedios altos repetidos
        for (int i = 0; i < 50; i++) {
            if (promedios[i][1] == max) {
                maximas[x] = promedios[i][0];
                x++;
            }
        }


        //Impresión de el array con numeros de control de las máximas calificaciones (solo los valores del array que existen y no son 0)
        System.out.println("\nEl/los número(s) de control de el/los alumno(s) de mayor calificación es/son:");
        for (int i = 0; i < maximas.length; i++) {
            if (maximas[i] != 0) {
                System.out.println("\n----------------------------------\n"
                        + "Alumno " + maximas[i] +
                        "\n----------------------------------\n");
            }
        }

        //Impresión de alumnos aprobados y alumnos con derecho a nivelación
        System.out.println("\nLa cantidad de aprobados es de: " + aprob);
        System.out.println("La cantidad de alumnos con derecho a recuperación es de: " + nivel);
        System.out.println("La cantidad de reprobados es de: " + reprob);

    }
}
