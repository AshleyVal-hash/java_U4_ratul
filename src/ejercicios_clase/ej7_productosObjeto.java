package ejercicios_clase;

/**
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 */

class Producto {
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public double calcularValorTotal() {
        return precio * cantidad;
    }

    public String getName() {
        return nombre;
    }

}

public class ej7_productosObjeto {
    public static void main(String[] args) {
        Producto p = new Producto("carro", 100, 100);
        Producto[] m = new Producto[100];
        String me = "a";
        String name;

        System.out.println(p.getName());
        p.calcularValorTotal();

        for (int i = 0; i < m.length; i++) {
            me += i;
            m[i] = new Producto(me, i, i);
            name = m[i].getName();
            System.out.println(name);
            m[i].calcularValorTotal();
            System.out.println();

            me = "a";
        }
    }

}
