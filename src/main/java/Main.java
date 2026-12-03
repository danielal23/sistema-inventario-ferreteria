import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Producto> inventario = new ArrayList<>();

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE INVENTARIO =====");
            System.out.println("1. Registrar producto");
            System.out.println("2. Consultar inventario");
            System.out.println("3. Buscar producto por ID");
            System.out.println("4. Actualizar inventario");
            System.out.println("5. Registrar entrada");
            System.out.println("6. Registrar salida");
            System.out.println("7. Salir");
            System.out.print("Selecciona una opcion: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    registrarProducto();
                    break;
                case 2:
                    consultarInventario();
                    break;
                case 3:
                    buscarProducto();
                    break;
                case 4:
                    actualizarInventario();
                    break;
                case 5:
                    registrarEntrada();
                    break;
                case 6:
                    registrarSalida();
                    break;
                case 7:
                    System.out.println("Gracias por utilizar el sistema.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 7);

        scanner.close();
    }

    private static void registrarProducto() {

        System.out.println("\n--- REGISTRAR PRODUCTO ---");

        System.out.print("ID: ");
        int id = leerEntero();

        if (buscarPorId(id) != null) {
            System.out.println("Ya existe un producto con ese ID.");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        if (nombre.trim().isEmpty()) {
            System.out.println("El nombre no puede estar vacio.");
            return;
        }

        System.out.print("Precio: ");
        double precio = leerDouble();

        if (precio < 0) {
            System.out.println("El precio no puede ser negativo.");
            return;
        }

        System.out.print("Cantidad inicial: ");
        int cantidad = leerEntero();

        if (cantidad < 0) {
            System.out.println("La cantidad no puede ser negativa.");
            return;
        }

        Producto producto = new Producto(id, nombre, precio, cantidad);
        inventario.add(producto);

        System.out.println("Producto registrado correctamente.");
    }

    private static void consultarInventario() {

        System.out.println("\n--- INVENTARIO ---");

        if (inventario.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        for (Producto producto : inventario) {
            System.out.println("-------------------------");
            producto.mostrarInformacion();
        }
    }

    private static void buscarProducto() {

        System.out.print("\nIngresa el ID del producto: ");
        int id = leerEntero();

        Producto producto = buscarPorId(id);

        if (producto == null) {
            System.out.println("Producto no encontrado.");
        } else {
            producto.mostrarInformacion();
        }
    }

    private static void actualizarInventario() {

        Producto producto = solicitarProducto();

        if (producto == null) return;

        System.out.print("Nueva cantidad: ");
        int cantidad = leerEntero();

        try {
            producto.actualizarCantidad(cantidad);
            System.out.println("Inventario actualizado correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void registrarEntrada() {

        Producto producto = solicitarProducto();

        if (producto == null) return;

        System.out.print("Cantidad que ingresa: ");
        int cantidad = leerEntero();

        try {
            producto.registrarEntrada(cantidad);
            System.out.println("Entrada registrada correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void registrarSalida() {

        Producto producto = solicitarProducto();

        if (producto == null) return;

        System.out.print("Cantidad que sale: ");
        int cantidad = leerEntero();

        try {
            producto.registrarSalida(cantidad);
            System.out.println("Salida registrada correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static Producto solicitarProducto() {

        System.out.print("Ingresa el ID del producto: ");
        int id = leerEntero();

        Producto producto = buscarPorId(id);

        if (producto == null) {
            System.out.println("Producto no encontrado.");
        }

        return producto;
    }

    private static Producto buscarPorId(int id) {

        for (Producto producto : inventario) {
            if (producto.getId() == id) {
                return producto;
            }
        }

        return null;
    }

    private static int leerEntero() {

        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ingresa un numero entero valido: ");
            }
        }
    }

    private static double leerDouble() {

        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ingresa un precio valido: ");
            }
        }
    }
}
