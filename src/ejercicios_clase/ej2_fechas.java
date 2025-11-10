package ejercicios_clase;

import javax.swing.JOptionPane;

/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Diseñe un programa que imprima la fecha en palabras a partir de la representación siguiente:
S,DD,MM,AAAA en donde:
S = Día de la semana, 1 a 7 (1=lunes; 2=martes; etc)
DD = Día del mes, 1 a 30 o 31, según el mes. Fijar el mes de febrero con 28 días.
AAAA = El año.
 */
public class ej2_fechas {
    public static void main(String[] args) {
        String fecha = "1,15,03,2023"; // Ejemplo de fecha en formato S,DD,MM,AAAA
        fecha = JOptionPane.showInputDialog("Ingrese la fecha en el formato S,DD,MM,AAAA (ejemplo: 1,15,03,2023, importante usar comas):").trim();

        String[] partes = fecha.split(",");

        int diaSemana = Integer.parseInt(partes[0]);
        int dia = Integer.parseInt(partes[1]);
        int mes = Integer.parseInt(partes[2]);
        int anio = Integer.parseInt(partes[3]);

        if (diaSemana < 1 || diaSemana > 7 || dia < 1 || dia > 31 || mes < 1 || mes > 12) {
            System.out.println("Fecha inválida.");
            return;
        }

        int[] diasMes = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        
        if (dia > diasMes[mes]) {
            System.out.println("Días inválidos para el mes dado.");
            return;
        }

        String[] diasSemana = {"lunes", "martes", "miércoles", "jueves", "viernes", "sábado", "domingo"};
        String[] meses = {"enero", "febrero", "marzo", "abril", "mayo", "junio", "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"};

        String fechaEnPalabras = String.format("Hoy es %s, %d de %s de %d.", diasSemana[diaSemana - 1], dia, meses[mes - 1], anio);
        System.out.println(fechaEnPalabras);
    }
}
