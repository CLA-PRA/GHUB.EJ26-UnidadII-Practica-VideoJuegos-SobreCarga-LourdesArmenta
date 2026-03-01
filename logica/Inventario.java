package logica;


/**
 * Inventario que gestiona videojuegos usando arreglos paralelos.
 * - catalogo[i] corresponde a stock[i]
 * - size indica cuántas posiciones están ocupadas
 * No realiza I/O. Expone métodos de solo lectura para la UI (tamano/enPosicion/stockEnPosicion).
 */


public class Inventario{

    private final Videojuego[] catalogo;
    private final int[] stock;
    private int tamanio = 0;

    public Inventario(int capacidad) {
        
        this.catalogo = new Videojuego[capacidad];
        this.stock = new int[capacidad];
    }

    public void registrar(Videojuego juego, int existenciasIniciales) {
        
        registrar(juego.getId(), juego.getTitulo(), juego.getPrecio(), existenciasIniciales);
    }

    /** Sobrecarga: registrar por campos. */
    public void registrar(String id, String titulo, double precio, int existenciasIniciales) {
        
        if (!validarNuevoId(id)) {
            System.out.println("No se pudo registrar el juego");
            return;
        }
        Videojuego v = new Videojuego(id, titulo, precio);
        catalogo[tamanio] = v;
        stock[tamanio] = existenciasIniciales;
        tamanio++;
    }

    public int existencias(String id) {
        int idx = indexOf(id);
        if (idx < 0) 
            return -1;
        return stock[idx];
    }

    public boolean hayStock(String id, int cantidad) {
        if (cantidad <= 0) 
            return false;
        int idx = indexOf(id);
        if (idx < 0) 
            return false;
        return stock[idx] >= cantidad;
    }

    public boolean retirar(String id, int cantidad) {
        if (cantidad <= 0) 
            return false;
        int idx = indexOf(id);
        if (idx < 0) 
            return false;
        if (stock[idx] < cantidad) 
            return false;
        stock[idx] -= cantidad;
        return true;
    }

    public boolean reabastecer(String id, int cantidad) {
        if (cantidad <= 0) 
            return false;
        int idx = indexOf(id);
        if (idx < 0) 
            return false;
        stock[idx] += cantidad;
        return true;
    }

    /** Retorna el Videojuego por id (referencia del catálogo), o null si no existe. */
    public Videojuego obtener(String id) {
        int idx = indexOf(id);
        if (idx < 0)
             return null;
        return catalogo[idx];
    }

    // ================== Métodos de acceso para UI ==================

    /** Retorna la cantidad de videojuegos registrados. */
    public int getTamanio() {
        return tamanio;
    }

    /** Retorna el videojuego en la posición i del catálogo, o null si está fuera de rango. */
    public Videojuego enPosicion(int i) {
        if (i < 0 || i >= tamanio) 
            return null;
        return catalogo[i];
    }

    /** Retorna el stock en la posición i, o -1 si está fuera de rango. */
    public int stockEnPosicion(int i) {
        if (i < 0 || i >= tamanio) 
            return -1;
        return stock[i];
    }

    // ================== Auxiliares ==================

    /** Búsqueda lineal por id. */
    private int indexOf(String id) {
        if (id == null || id.isBlank()) return -1;
        String buscado = id.trim();
        for (int i = 0; i < tamanio; i++) {
            if (catalogo[i].getId().equals(buscado)) {
                return i;
            }
        }
        return -1;
    }

    /** Valida id nuevo, capacidad y duplicados. */
    private boolean validarNuevoId(String id) {
        if (id == null || id.isBlank()) 
            return false;
        if (tamanio >= catalogo.length) 
            return false;
        if (indexOf(id) >= 0)
            return false;
        return true;
    }

    
}