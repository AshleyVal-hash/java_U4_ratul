package ejercicios_clase;
/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 */

public class ej8_arrayProductos {
    public static void main(String[] args) {
        Producto[] prod = {
            new Producto("Mouse", 100, 5),
            new Producto("teclado gei", 100, 3),
            new Producto("no", 10, 100)
        };

        double totalInv = 0;

        for (Producto p : prod) {
            totalInv += p.calcularValorTotal();
            System.out.println(p.getName());
        }

         System.out.println("Total de todos los productos: "+totalInv);
    }
}
