package logica;

import java.util.Objects;


/**
 * Modelo de dominio para un VideoJuego.
 * Unidad II: encapsulamiento, constructores y sobrecarga.
 */


public class Videojuego{

private String id;
    private String titulo;
    private double precio;

    public Videojuego() {
        this("NA", "Sin título", 0.0);
    }

    public Videojuego(String id, String titulo, double precio) {
        
        this.id = id.trim();
        this.titulo = titulo.trim();
        this.precio = precio;
    }

    public Videojuego(Videojuego otro) {
        
        this.id = otro.id;
        this.titulo = otro.titulo;
        this.precio = otro.precio;
    }

    public String getId() { 
        return id; 
    }
    public String getTitulo() {
         return titulo; 
    }
    public double getPrecio() { 
        return precio; 
    }

    public void setTitulo(String titulo) {
       
        this.titulo = titulo.trim();
    }

    public void setPrecio(double precio) {
        
        this.precio = precio;
    }

    /** Descuento por porcentaje [0,100]. */
    public double precioConDescuento(double porcentaje) {
        
        return this.precio * (1.0 - porcentaje / 100.0);
    }

    /** Sobrecarga por cupón: GAMER10=10%, GAMER20=20%, otro=0%. */
    public double precioConDescuento(String cupon) {
        double pct = 0.0;
        if (cupon != null) {
            switch (cupon.trim().toUpperCase()) {
                case "GAMER10": 
                    pct = 10.0; 
                    break;
                case "GAMER20":
                    pct = 20.0; 
                    break;
                default: pct = 0.0;
            }
        }
        return precioConDescuento(pct);
    }

    @Override
    public String toString() {
        return id + " - " + titulo + " ($" + precio + ")";
    }

    

}