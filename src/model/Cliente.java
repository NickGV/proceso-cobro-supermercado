package model;

import java.util.List;

/**
 * Clase que representa un cliente del supermercado.
 * Contiene la lista de productos que va a comprar.
 */
public class Cliente {
    private String nombreCliente;
    // Lista de líneas de compra (producto + cantidad)
    private List<ClienteProducto> productos;

    /**
     * Constructor de la clase Cliente.
     *
     * @param nombreCliente Nombre del cliente.
     * @param productos     Lista de productos que lleva el cliente.
     */
    public Cliente(String nombreCliente, List<ClienteProducto> productos) {
        this.nombreCliente = nombreCliente;
        this.productos = productos;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public List<ClienteProducto> getProductos() {
        return productos;
    }

    /**
     * Calcula el costo total de los productos del cliente.
     *
     * @return Suma de los precios de todos los productos.
     */
    public double calcularCostoTotal() {
        double total = 0;
        for (ClienteProducto cp : productos) {
            total += cp.getSubtotal();
        }
        return total;
    }

    /**
     * Obtiene el número total de productos.
     *
     * @return Cantidad de productos en la lista.
     */
    public int totalProductos() {
        int total = 0;
        for (ClienteProducto cp : productos) {
            total += cp.getCantidad();
        }
        return total;
    }

    /**
     * Devuelve el número de líneas distintas de productos.
     */
    public int totalLineas() {
        return productos.size();
    }
}
