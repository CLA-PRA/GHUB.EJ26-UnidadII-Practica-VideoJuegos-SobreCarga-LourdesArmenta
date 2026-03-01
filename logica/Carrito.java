package logica;


/**
 * Carrito con asociación 1:1 a Inventario.
 * Guarda (id, cantidad) en arreglos paralelos.
 * No realiza I/O. Expone getters de solo lectura para que la UI liste contenidos.
 */


public class Carrito{

    private final String[] ids;
    private final int[] cantidades;
    private int tamanio = 0;

    // Asociación estable con Inventario (1 a 1)
    private final Inventario inventario;

    public Carrito(int capacidad, Inventario inventario) {
        int cap;
        if (capacidad <= 0) {
            cap = 1;
        } else {
            cap = capacidad;
        }
        this.ids = new String[cap];
        this.cantidades = new int[cap];
        if (inventario != null) {
            this.inventario = inventario;
        } else {
            this.inventario = null;
        }
    }

    /** Agrega por id; valida y reserva stock en el Inventario asociado. */
    public boolean agregar(String id, int cantidad) {
        // TODO 1: validar precondiciones mínimas.
        // - Si inventario es null, regresar false.
        // - Si cantidad <= 0, regresar false.
        // - Si no hay stock suficiente para ese id, regresar false.

        // TODO 2: reservar stock en inventario antes de modificar el carrito.
        // - Llamar a inventario.retirar(id, cantidad).
        // - Si falla, regresar false.

        // TODO 3: buscar si el id ya existe en el carrito.
        // - Usar indexOf(id).

        // TODO 4: actualizar carrito según el caso.
        // - Si ya existe: sumar cantidad a la posición encontrada.
        // - Si no existe: validar que haya espacio.
        // - Si está lleno: regresar false.
        // - Si hay espacio: guardar id.trim(), guardar cantidad e incrementar tamanio.

        // TODO 5: regresar true cuando la operación termine correctamente.
        return false;
    }

    /** Sobrecarga: agrega recibiendo un Videojuego (dependencia, no se almacena). */
    public boolean agregar(Videojuego juego, int cantidad) {
       if (juego == null) return false;
        // TODO: delegar correctamente al método agregar(String id, int cantidad)
        return false;
    }

    /** Elimina cantidad por id y devuelve stock al Inventario. */
    public boolean eliminar(String id, int cantidad) {
        if (inventario == null) 
            return false;
        if (cantidad <= 0) 
            return false;
        int idx = indexOf(id);
        if (idx < 0) 
            return false;
        if (cantidades[idx] < cantidad) 
            return false;

        // devuelve al inventario
        if (!inventario.reabastecer(id, cantidad)) return false;

        // actualiza carrito
        cantidades[idx] -= cantidad;
        if (cantidades[idx] == 0) {
            removeAt(idx);
        }
        return true;
    }

    public int getCantidad(String id) {
        int idx = indexOf(id);
        if (idx < 0) {
            return 0;
        } else {
            return cantidades[idx];
        }
    }

    /** Suma precios consultando al Inventario (dependencia indirecta con Videojuego). */
    public double total() {
        double suma = 0.0;
        for (int i = 0; i < tamanio; i++) {
            double precio = inventario.obtener(ids[i]).getPrecio();
            suma += precio * cantidades[i];
        }
        return suma;
    }

    public double totalConDescuento(double porcentaje) {
        double pct;
        if (porcentaje < 0 || porcentaje > 100) {
            pct = 0.0;
        } else {
            pct = porcentaje;
        }
        return total() * (1.0 - pct / 100.0);
    }

    /** Sobrecarga por cupón (GAMER10=10%, GAMER20=20%). */
    public double totalConDescuento(String cupon) {
        // TODO 1: definir una variable de porcentaje inicial en 0.0.

        // TODO 2: validar si el cupón no es null.
        // - Normalizar con trim() y toUpperCase().

        // TODO 3: mapear cupón a porcentaje usando switch.
        // - "GAMER10" -> 10.0
        // - "GAMER20" -> 20.0
        // - Cualquier otro -> 0.0

        // TODO 4: delegar el cálculo al método totalConDescuento(double).
        return totalConDescuento(0.0);
    }

    // ================== Métodos de acceso para UI ==================

    /** Retorna la cantidad de ítems en el carrito. */
    public int getTamanio() {
        return tamanio;
    }

    /** Retorna el id en la posición i del carrito, o null si está fuera de rango. */
    public String idEnPosicion(int i) {
        if (i < 0 || i >= tamanio) return null;
        return ids[i];
    }

    /** Retorna la cantidad en la posición i del carrito, o -1 si está fuera de rango. */
    public int cantidadEnPosicion(int i) {
        if (i < 0 || i >= tamanio) return -1;
        return cantidades[i];
    }

    // ================== Auxiliares ==================

    /** Búsqueda lineal del id en el carrito. */
    private int indexOf(String id) {
        if (id == null || id.isBlank()) 
            return -1;
        String buscado = id.trim();
        for (int i = 0; i < tamanio; i++) {
            if (ids[i].equals(buscado)) return i;
        }
        return -1;
    }

    /** Elimina en índice y compacta manteniendo el orden. */
    private void removeAt(int idx) {
        for (int i = idx; i < tamanio - 1; i++) {
            ids[i] = ids[i + 1];
            cantidades[i] = cantidades[i + 1];
        }
        ids[tamanio - 1] = null;
        cantidades[tamanio - 1] = 0;
        tamanio--;
    }

    
}