package EjerciciosDocs;

import java.util.Random;


/**
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         El departamento de policía de la ciudad de Tuxtepec ha acumulado
 *         información referente a las infracciones de
 *         los límites de velocidad durante un determinado periodo de tiempo. El
 *         departamento
 * 
 *         ha dividido la ciudad en
 *         cuatro cuadrantes y desea realizar una estadística de las
 *         infracciones a los límites de velocidad en cada uno de
 *         ellos. Para cada infracción se ha preparado una tarjeta que contiene
 *         la siguiente información:
 * 
 * 
 *         - numero de registro del vehículo;
 *         - cuadrante en el que se produjo la infracción
 *         - limite de velocidad en milla por hora
 * 
 * 
 *         Elabore un programa para producir 2 informes; el 1o. Que contiene una
 *         lista de la multa de velocidad
 *         recolectadas, donde la multa se calcula como la suma del costo de la
 *         corte ($20,000) mas $ 1,250 por cada mph que
 *         exceda la velocidad limite. Prepare una tabla con los siguientes
 *         resultados:
 *         INFRACCIONES A LOS LIMITES DE VELOCIDAD
 * 
 * 
 *         |Registro del| |Velocidad| |Velocidad| |Multa|
 *         |vehículo| |registrada(MPH)| |limite|
 * 
 * 
 *         Este informe debe ser seguido de un segundo en el cual se proporcione
 *         un análisis de las infracciones por cuadrante.
 *         Para cada uno de los 4 cuadrantes mencionados, debe darse el numero
 *         de infracciones y la multa promedio.
 */
public class ej23_tuxtepec {
    public static void main(String[] args) {
        int cuad, lim;

        Random r = new Random(123456);
        // registros para guardar
        // 0 -> numero de registro
        // 1 -> velocidad registrada mph
        // 2 -> velocidad límite (según cuadrante)
        // 3 -> multa ((registros[1][i] - registros[2][i]) * 1250) + 20000
        int[][] registros = new int[4][50];

        // informe 2 para guardar:
        // 0 -> numero de infracciones
        // 1 -> promedio de multas
        double[][] informe2 = new double[2][4];

        String[] numsMatricula = {
            "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"
        };

        StringBuilder placa = new StringBuilder();


     

        System.out.println("--------------------MULTAS DE LA CIUDAD----------------------");
        for (int i = 0; i < registros[0].length; i++) {
            // llenado de numero de matricula
            registros[0][i] = r.nextInt(100000) + 10000;
            // llenado de velocidad registrada
            registros[1][i] = r.nextInt(150) + 200;

            // Cuadrantes
            cuad = r.nextInt(4) + 1;

            for (int n = 0; n < 4; n++) {
                placa.append(numsMatricula[r.nextInt(numsMatricula.length) - 1]);
            }

            // Límite según cuadrante seleccionado
            switch (cuad) {
                case 1 -> {
                    lim = 60;
                }
                case 2 -> {
                    lim = 100;
                }
                case 3 -> {
                    lim = 70;
                }
                case 4 -> {
                    lim = 150;
                }
                default -> {
                    System.err.println("Valor inválido");
                    lim = 0;
                    System.exit(0);
                }
            }

            // Se le asigna límite a la matriz
            registros[2][i] = lim;

            // se le suma cantidad de infracciones al cuadrante
            informe2[0][cuad - 1] += 1;

            // multa
            registros[3][i] = ((registros[1][i] - registros[2][i]) * 1250) + 20000;

            System.out.printf("\n------------------------------MULTA %d--------------------------------\n"
                    + "Número de matrícula: %s-%d\n" +
                    "Velocidad registrada: %d\n" +
                    "Velocidad límite del cuadrante %d: %d\n" +
                    "Multa: $%d\n" +
                    "--------------------------------------------------------------\n", (i + 1), placa.toString(), registros[0][i],
                    registros[1][i],
                    cuad, registros[2][i], registros[3][i]);

                    placa.setLength(0);

        }


        System.out.println("\n\n-------------------INFORME DE MULTAS-----------------------\n");
        for (int i = 0; i < informe2[0].length; i++) {

            // promedio de infracciones en cada cuadrante
            informe2[1][i] = informe2[0][i] / registros[0].length;

            System.out.printf(
                    "Cuadrante: %d\n" +
                            "Numero de infracciones: %.1f\n" +
                            "Promedio de infracciones por cuadrante: %.2f%%\n",
                    (i + 1), informe2[0][i], informe2[1][i] * 100);

            System.out.println("---------------------------------------------------------------------");
        }

    }

}
