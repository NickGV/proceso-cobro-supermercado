package model;

/**
 * Clase que representa un producto del supermercado.
 * Cumple con el principio de responsabilidad única (SRP) al solo contener datos del producto.
 */
public class Producto {
    private String nombre;
    private double precio;
    private int tiempoProcesamiento; // En milisegundos

    /**
     * Constructor de la clase Producto.
     *
     * @param nombre              Nombre del producto.
     * @param precio              Precio del producto.
     * @param tiempoProcesamiento Tiempo que tarda en ser procesado en caja (ms).
     */
    public Producto(String nombre, double precio, int tiempoProcesamiento) {
        this.nombre = nombre;
        this.precio = precio;
        this.tiempoProcesamiento = tiempoProcesamiento;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getTiempoProcesamiento() {
        return tiempoProcesamiento;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", tiempo=" + tiempoProcesamiento + "ms" +
                '}';
    }
}
