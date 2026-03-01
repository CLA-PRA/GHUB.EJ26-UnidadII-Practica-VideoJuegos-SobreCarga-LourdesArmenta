package miTest;

import miPrincipal.*;
import logica.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void testRegistrarVideojuegoEnInventario() {
        // Arrange
        Inventario inventario = new Inventario(10);
        
        // Act
        inventario.registrar("GOD1", "God of War", 59.99, 5);
        
        // Assert
        assertEquals(1, inventario.getTamanio());
        Videojuego juego = inventario.obtener("GOD1");
        assertNotNull(juego);
        assertEquals("GOD1", juego.getId());
        assertEquals("God of War", juego.getTitulo());
        assertEquals(59.99, juego.getPrecio());
        assertEquals(5, inventario.existencias("GOD1"));
    }

    @Test
    void testAgregarProductoAlCarrito() {
        // Arrange
        Inventario inventario = new Inventario(10);
        inventario.registrar("ELF2", "The Legend of Zelda", 49.99, 3);
        
        Carrito carrito = new Carrito(5, inventario);
        
        // Act
        boolean resultado = carrito.agregar("ELF2", 2);
        
        // Assert
        assertTrue(resultado);
        assertEquals(2, carrito.getCantidad("ELF2"));
        assertEquals(1, inventario.existencias("ELF2")); // Se redujo el stock
    }

    @Test
    void testCalcularPrecioConDescuentoPorCupon() {
        // Arrange
        Videojuego juego = new Videojuego("HLO3", "Halo Infinite", 69.99);
        
        // Act
        double precioConGAMER10 = juego.precioConDescuento("GAMER10");
        double precioConGAMER20 = juego.precioConDescuento("GAMER20");
        double precioSinDescuento = juego.precioConDescuento("INVALIDO");
        
        // Assert
        assertEquals(62.99, precioConGAMER10, 0.01);  // 69.99 * 0.9
        assertEquals(55.99, precioConGAMER20, 0.01);  // 69.99 * 0.8
        assertEquals(69.99, precioSinDescuento, 0.01); // Sin descuento
    }

    @Test
    void testEliminarProductoDelCarritoYDevolverStock() {
        // Arrange
        Inventario inventario = new Inventario(10);
        inventario.registrar("PRT4", "Elden Ring", 59.99, 4);
        
        Carrito carrito = new Carrito(5, inventario);
        carrito.agregar("PRT4", 3);
        
        int stockAntes = inventario.existencias("PRT4");
        
        // Act
        boolean resultado = carrito.eliminar("PRT4", 2);
        
        // Assert
        assertTrue(resultado);
        assertEquals(1, carrito.getCantidad("PRT4")); // Queda 1 en el carrito
        assertEquals(3, inventario.existencias("PRT4")); // Se devolvió stock
    }

    
}