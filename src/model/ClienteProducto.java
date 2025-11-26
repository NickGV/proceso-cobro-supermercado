package model;

/**
 * Representa una línea de compra de un cliente: un producto y su cantidad.
 */
public class ClienteProducto {
    private final Producto producto;
    private final int cantidad;

    /**
     * @param producto Producto asociado.
     * @param cantidad Cantidad adquirida (>=1).
     */
    public ClienteProducto(Producto producto, int cantidad) {
        if (cantidad < 1) {
            throw new IllegalArgumentException("La cantidad debe ser >= 1");
        }
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    /**
     * Subtotal = precio unitario * cantidad.
     */
    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    /**
     * Tiempo total estimado para esta línea.
     */
    public int getTiempoTotalProcesamiento() {
        return producto.getTiempoProcesamiento() * cantidad;
    }

    @Override
    public String toString() {
        return producto.getNombre() + " x" + cantidad + " = $" + String.format("%.2f", getSubtotal());
    }
}