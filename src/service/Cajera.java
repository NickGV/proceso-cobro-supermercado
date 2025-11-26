package service;

import model.Cliente;
import model.ClienteProducto;

import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import java.util.List;

/**
 * Clase Cajera que simula el proceso de cobro en un hilo independiente.
 * Procesa una cola de múltiples clientes.
 */
public class Cajera extends Thread {
    private String nombreCajera;
    private List<Cliente> colaClientes;
    private long timeStampInicial;
    private JTextArea logArea; // Referencia al área de texto de la GUI para imprimir logs

    /**
     * Constructor de la Cajera.
     *
     * @param nombreCajera  Nombre de la cajera.
     * @param colaClientes  Cola de clientes a procesar.
     * @param timeStamp     Tiempo inicial de referencia.
     * @param logArea       Componente de la GUI para mostrar el progreso.
     */
    public Cajera(String nombreCajera, List<Cliente> colaClientes, long timeStamp, JTextArea logArea) {
        this.nombreCajera = nombreCajera;
        this.colaClientes = colaClientes;
        this.timeStampInicial = timeStamp;
        this.logArea = logArea;
    }
    
    /**
     * Obtiene el nombre de la cajera.
     */
    public String getNombreCajera() {
        return nombreCajera;
    }

    @Override
    public void run() {
        log(this.nombreCajera + " INICIA su turno con " + colaClientes.size() + " cliente(s) en cola");
        
        if (colaClientes.isEmpty()) {
            log(this.nombreCajera + " no tiene clientes asignados");
            return;
        }
        
        // Procesar cada cliente en la cola
        for (int i = 0; i < colaClientes.size(); i++) {
            Cliente cliente = colaClientes.get(i);
            long tiempoInicioCliente = System.currentTimeMillis();
            
            log("\n" + this.nombreCajera + " COMIENZA a atender al " + 
                cliente.getNombreCliente() + " (" + (i + 1) + "/" + colaClientes.size() + ") [" +
                cliente.totalProductos() + " unidades | " + cliente.totalLineas() + " líneas] - Tiempo: " + 
                (System.currentTimeMillis() - this.timeStampInicial) / 1000.0 + "s");

            double costoTotalCliente = 0;

            // Procesar cada producto del cliente
            for (ClienteProducto cp : cliente.getProductos()) {
                int tiempoLinea = cp.getTiempoTotalProcesamiento();
                this.esperarXsegundos(tiempoLinea);
                costoTotalCliente += cp.getSubtotal();
                log("  [" + this.nombreCajera + "] " + cliente.getNombreCliente() +
                        " - Producto: " + cp.getProducto().getNombre() +
                        " | Cantidad: " + cp.getCantidad() +
                        " | Precio Unit: $" + String.format("%.2f", cp.getProducto().getPrecio()) +
                        " | Subtotal: $" + String.format("%.2f", cp.getSubtotal()) +
                        " | Tiempo línea: " + tiempoLinea + "ms");
            }
            
            long tiempoFinCliente = System.currentTimeMillis();
            double tiempoCliente = (tiempoFinCliente - tiempoInicioCliente) / 1000.0;

            log(this.nombreCajera + " FINALIZÓ atención de " + cliente.getNombreCliente() + 
                " | Costo Total: $" + String.format("%.2f", costoTotalCliente) + 
                " | Tiempo de atención: " + String.format("%.2f", tiempoCliente) + "s" +
                " | Tiempo acumulado: " + (tiempoFinCliente - this.timeStampInicial) / 1000.0 + "s\n" +
                "-".repeat(70));
        }
        
        log("\n" + this.nombreCajera + " HA TERMINADO SU TURNO - Atendió " + colaClientes.size() + " cliente(s)\n" +
            "=".repeat(70));
    }

    /**
     * Simula el tiempo de procesamiento del producto.
     *
     * @param milisegundos Tiempo en milisegundos.
     */
    private void esperarXsegundos(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log("Error: La cajera " + nombreCajera + " fue interrumpida.");
        }
    }

    /**
     * Método auxiliar para imprimir en la consola y en la GUI de forma segura.
     *
     * @param mensaje Mensaje a imprimir.
     */
    private void log(String mensaje) {
        // Imprimir en consola (requisito obligatorio)
        System.out.println(mensaje);

        // Actualizar GUI en el hilo de despacho de eventos
        SwingUtilities.invokeLater(() -> {
            if (logArea != null) {
                logArea.append(mensaje + "\n");
                // Auto-scroll
                logArea.setCaretPosition(logArea.getDocument().getLength());
            }
        });
    }
}
