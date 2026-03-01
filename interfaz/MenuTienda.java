package interfaz;

import logica.Carrito;
import logica.Inventario;
import logica.Videojuego;

import java.util.Locale;

public class MenuTienda {

    private final Lector in = new Lector();
    private final Inventario inventario;
    private final Carrito carrito;

    public MenuTienda(Inventario inventario, Carrito carrito) {
        this.inventario = inventario;
        this.carrito = carrito;
    }

    public void correr() {
        int opcion;
        do {
            mostrarMenu();
            opcion = in.leerEntero("Elige una opción: ");
            
                switch (opcion) {
                    case 1 : registrarVideoJuego();
                        break;
                    case 2 : listarCatalogo();
                        break;
                    case 3 : reabastecer();
                        break;
                    case 4 : retirar();
                        break;
                    case 5 : agregarAlCarritoPorId();
                        break;
                    case 6 : agregarAlCarritoPorObjeto();
                        break;
                    case 7 : eliminarDelCarrito();
                        break;
                    case 8 : verCarrito();
                        break;
                    case 9 : totalSinDescuento();
                         break;
                    case 10 : totalConPorcentaje();
                        break;
                    case 11 : totalConCupon();
                         break;
                    case 0 : System.out.println("Saliendo... ¡Gracias!");
                        break;
                    default : System.out.println("Opción no válida.");
                }
            
            System.out.println();
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println("===== TIENDA DE VIDEOJUEGOS (Unidad II) =====");
        System.out.println("1) Registrar videojuego");
        System.out.println("2) Listar catálogo");
        System.out.println("3) Reabastecer stock");
        System.out.println("4) Retirar stock");
        System.out.println("5) Agregar al carrito (por ID)");
        System.out.println("6) Agregar al carrito (por objeto)");
        System.out.println("7) Eliminar del carrito");
        System.out.println("8) Ver carrito");
        System.out.println("9) Total sin descuento");
        System.out.println("10) Total con % de descuento");
        System.out.println("11) Total con cupón (GAMER10/GAMER20)");
        System.out.println("0) Salir");
    }

    private void registrarVideoJuego() {
        System.out.println("--- Registrar videojuego ---");
        String id = in.leerLinea("ID: ");
        String titulo = in.leerLinea("Título: ");
        double precio = in.leerDouble("Precio: ");
        int existencias = in.leerEntero("Existencias iniciales: ");
        inventario.registrar(id, titulo, precio, existencias);
        System.out.println("✔ Registrado.");
    }

    private void listarCatalogo() {
        System.out.println("--- Catálogo ---");
        
        if (inventario.getTamanio() == 0) {
            System.out.println("(Vacío)");
            return;
        }
        for (int i = 0; i < inventario.getTamanio(); i++) {
            Videojuego v = inventario.enPosicion(i);
            int st = inventario.stockEnPosicion(i);
            System.out.println("• " + v + " | stock: " + st);
        }
    }

private void reabastecer() {
        System.out.println("--- Reabastecer stock ---");
        String id = in.leerLinea("ID: ");
        int cantidad = in.leerEntero("Cantidad a reabastecer: ");
        inventario.reabastecer(id, cantidad);
        System.out.println("✔ Stock actual: " + inventario.existencias(id));
    }

    private void retirar() {
        System.out.println("--- Retirar stock ---");
        String id = in.leerLinea("ID: ");
        int cantidad = in.leerEntero("Cantidad a retirar: ");
        inventario.retirar(id, cantidad);
        System.out.println("✔ Stock actual: " + inventario.existencias(id));
    }

    private void agregarAlCarritoPorId() {
        System.out.println("--- Agregar al carrito (por ID) ---");
        String id = in.leerLinea("ID: ");
        int cantidad = in.leerEntero("Cantidad: ");
        carrito.agregar(id, cantidad);
        System.out.println("✔ En carrito (" + id + "): " + carrito.getCantidad(id));
        System.out.println("Stock restante: " + inventario.existencias(id));
    }

    private void agregarAlCarritoPorObjeto() {
        System.out.println("--- Agregar al carrito (por objeto) ---");
        String id = in.leerLinea("ID: ");
        int cantidad = in.leerEntero("Cantidad: ");
        Videojuego juego = inventario.obtener(id);
        carrito.agregar(juego, cantidad);
        System.out.println("✔ En carrito (" + id + "): " + carrito.getCantidad(id));
        System.out.println("Stock restante: " + inventario.existencias(id));
    }

    private void eliminarDelCarrito() {
        System.out.println("--- Eliminar del carrito ---");
        String id = in.leerLinea("ID: ");
        int cantidad = in.leerEntero("Cantidad: ");
        carrito.eliminar(id, cantidad);
        System.out.println("✔ En carrito (" + id + "): " + carrito.getCantidad(id));
    }

    private void verCarrito() {
        System.out.println("--- Carrito ---");
        if (carrito.getTamanio() == 0) {
            System.out.println("(Vacío)");
            return;
        }
        for (int i = 0; i < carrito.getTamanio(); i++) {
            String id = carrito.idEnPosicion(i);
            int cant = carrito.cantidadEnPosicion(i);
            double precio = inventario.obtener(id).getPrecio();
            System.out.println("• " + id + " x " + cant + " @ $" + String.format(Locale.US, "%.2f", precio));
        }
        System.out.println("Total: $" + String.format(Locale.US, "%.2f", carrito.total()));
    }

    private void totalSinDescuento() {
        System.out.println("--- Total sin descuento ---");
        System.out.println("Total: $" + String.format(Locale.US, "%.2f", carrito.total()));
    }

    private void totalConPorcentaje() {
        System.out.println("--- Total con % de descuento ---");
        double pct = in.leerDouble("Porcentaje [0-100]: ");
        System.out.println("Total: $" + String.format(Locale.US, "%.2f", carrito.totalConDescuento(pct)));
    }

    private void totalConCupon() {
        System.out.println("--- Total con cupón ---");
        String cupon = in.leerLinea("Cupón (GAMER10 / GAMER20 / otro): ");
        System.out.println("Total: $" + String.format(Locale.US, "%.2f", carrito.totalConDescuento(cupon)));
    }
}

