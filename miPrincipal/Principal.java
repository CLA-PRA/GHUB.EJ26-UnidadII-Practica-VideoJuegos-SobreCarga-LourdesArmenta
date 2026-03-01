package miPrincipal;

import logica.Inventario;
import logica.Carrito;
import interfaz.MenuTienda;

public class Principal {

    public static void main(String[] args) {
        // Crear inventario con capacidad para 100 videojuegos
        Inventario inventario = new Inventario(100);
        
        // Crear carrito con capacidad para 50 ítems
        Carrito carrito = new Carrito(50, inventario);
        
        // Crear menú de tienda
        MenuTienda menu = new MenuTienda(inventario, carrito);
        
        // Ejecutar el menú
        menu.correr();
    }
}