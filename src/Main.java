import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> carrito = new ArrayList<>();
        boolean continuar = true;

        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion(sc);
            switch (opcion) {
                case 1:
                    System.out.print("Ingrese precio del producto: ");
                    double precio = sc.nextDouble();
                    agregarProducto(carrito, precio);
                    break;
                case 3:
                    pagar(carrito, sc);
                    break;
                case 4:
                    System.out.println("Gracias por su compra. Hasta pronto.");
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida, por favor intente nuevamente.");
                    break;
            }
        }
        sc.close();
    }

    static void mostrarMenu() {
        System.out.println("\n--- Tienda Express ---");
        System.out.println("1. Agregar producto");
        System.out.println("3. Pagar");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    static int leerOpcion(Scanner sc) {
        int opcion = -1;
        try {
            opcion = sc.nextInt();
        } catch (Exception e) {
            sc.nextLine(); // limpiar buffer
        }
        return opcion;
    }

    static void agregarProducto(List<Double> carrito, double precio) {
        carrito.add(precio);
        System.out.println("Producto agregado al carrito: $" + precio);
    }

    static double total(double base, double impuesto) {
        return base * (1 + impuesto);
    }

    static void confirmarCompra(String correo, double total) {
        if (correo.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) {
            System.out.println("\n--- Reporte de compra ---");
            System.out.println("Correo: " + correo);
            System.out.println("Total a pagar: $" + String.format("%.2f", total));
        } else {
            System.out.println("Correo inválido, compra no confirmada.");
        }
    }

    static void pagar(List<Double> carrito, Scanner sc) {
        if (carrito.isEmpty()) {
            System.out.println("El carrito está vacío, no se puede pagar.");
            return;
        }
        double suma = 0;
        for (double precio : carrito) {
            suma += precio;
        }
        double impuesto = 0.12;
        double totalPagar = total(suma, impuesto);

        sc.nextLine(); // limpiar buffer
        System.out.print("Ingrese correo para el reporte: ");
        String correo = sc.nextLine();

        confirmarCompra(correo, totalPagar);
        carrito.clear();
    }
}
