package Main;

import model.Cliente;
import model.Producto;
import model.ClienteProducto;
import service.Cajera;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Clase principal que inicia la aplicación de simulación de supermercado.
 * Contiene la interfaz gráfica (Swing) y la configuración inicial.
 */
public class SupermercadoApp extends JFrame {

    private JTextArea logArea;
    private JButton btnIniciar;
    private JSpinner spinnerCajeras;
    private JSpinner spinnerClientes;
    private JSpinner spinnerProductosPorCliente;
    private Random random;
    
    // Catálogo de nombres de productos
    private static final String[] NOMBRES_PRODUCTOS = {
        "Leche", "Pan", "Huevos", "Arroz", "Frutas", "Verduras",
        "Carne", "Pescado", "Yogurt", "Queso", "Galletas", "Cereales",
        "Pasta", "Aceite", "Azúcar", "Café", "Té", "Jugo",
        "Agua", "Refresco", "Chocolate", "Dulces", "Snacks", "Jabón",
        "Shampoo", "Papel Higiénico", "Detergente", "Limpiador"
    };

    public SupermercadoApp() {
        setTitle("Simulación de Cobro Supermercado - IUDigital");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        random = new Random();
        initComponents();
    }

    private void initComponents() {
        // Panel principal
        JPanel panel = new JPanel(new BorderLayout());

        // Panel de configuración (NORTH)
        JPanel configPanel = new JPanel();
        configPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        configPanel.setBorder(BorderFactory.createTitledBorder("Configuración de Simulación"));
        
        // Spinner para número de cajeras
        configPanel.add(new JLabel("Número de Cajeras:"));
        spinnerCajeras = new JSpinner(new SpinnerNumberModel(2, 1, 10, 1));
        spinnerCajeras.setPreferredSize(new Dimension(60, 25));
        configPanel.add(spinnerCajeras);
        
        // Spinner para número de clientes
        configPanel.add(new JLabel("Número de Clientes:"));
        spinnerClientes = new JSpinner(new SpinnerNumberModel(5, 1, 20, 1));
        spinnerClientes.setPreferredSize(new Dimension(60, 25));
        configPanel.add(spinnerClientes);
        
        // Spinner para productos por cliente
        configPanel.add(new JLabel("Productos por Cliente:"));
        spinnerProductosPorCliente = new JSpinner(new SpinnerNumberModel(3, 1, 15, 1));
        spinnerProductosPorCliente.setPreferredSize(new Dimension(60, 25));
        configPanel.add(spinnerProductosPorCliente);
        
        panel.add(configPanel, BorderLayout.NORTH);

        // Área de texto para logs (CENTER)
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        JScrollPane scrollPane = new JScrollPane(logArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Botón de inicio (SOUTH)
        btnIniciar = new JButton("Iniciar Cobro");
        btnIniciar.setFont(new Font("Arial", Font.BOLD, 14));
        btnIniciar.addActionListener(e -> iniciarSimulacion());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnIniciar);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);
    }

    private void iniciarSimulacion() {
        logArea.setText(""); // Limpiar logs anteriores
        btnIniciar.setEnabled(false); // Deshabilitar botón durante la ejecución
        
        // Obtener valores de configuración
        int numCajeras = (Integer) spinnerCajeras.getValue();
        int numClientes = (Integer) spinnerClientes.getValue();
        int productosPorCliente = (Integer) spinnerProductosPorCliente.getValue();
        
        logArea.append("=== CONFIGURACIÓN DE SIMULACIÓN ===\n");
        logArea.append("Cajeras: " + numCajeras + "\n");
        logArea.append("Clientes: " + numClientes + "\n");
        logArea.append("Productos por cliente: " + productosPorCliente + "\n");
        logArea.append("===================================\n\n");

        // Generar catálogo de productos
        List<Producto> catalogoProductos = generarCatalogoProductos(productosPorCliente * numClientes + 10);
        
        // Generar clientes con productos aleatorios
        List<Cliente> clientes = generarClientes(numClientes, productosPorCliente, catalogoProductos);
        
        // Distribuir clientes entre cajeras
        List<List<Cliente>> colasClientes = distribuirClientesEnColas(clientes, numCajeras);
        
        // Tiempo inicial de referencia
        long initialTime = System.currentTimeMillis();

        // Crear y arrancar cajeras con sus colas
        List<Cajera> cajeras = new ArrayList<>();
        for (int i = 0; i < numCajeras; i++) {
            Cajera cajera = new Cajera("Cajera " + (i + 1), colasClientes.get(i), initialTime, logArea);
            cajeras.add(cajera);
            cajera.start();
        }

        // Hilo monitor para reactivar el botón cuando terminen y mostrar métricas
        new Thread(() -> {
            try {
                // Esperar a que todas las cajeras terminen
                for (Cajera cajera : cajeras) {
                    cajera.join();
                }
                
                // Calcular métricas finales
                final long tiempoTotal = System.currentTimeMillis() - initialTime;
                final double tiempoPromedioCliente = tiempoTotal / (double) numClientes;
                double montoTemp = 0;
                
                for (Cliente cliente : clientes) {
                    montoTemp += cliente.calcularCostoTotal();
                }
                
                final double montoTotalRecaudado = montoTemp;
                
                // Mostrar resumen final
                SwingUtilities.invokeLater(() -> {
                    logArea.append("\n" + "=".repeat(70) + "\n");
                    logArea.append(">>> SIMULACIÓN FINALIZADA <<<\n");
                    logArea.append("\n=== MÉTRICAS FINALES ===\n");
                    logArea.append("Tiempo total de simulación: " + (tiempoTotal / 1000.0) + " segundos\n");
                    logArea.append("Tiempo promedio por cliente: " + String.format("%.2f", tiempoPromedioCliente / 1000.0) + " segundos\n");
                    logArea.append("Total de clientes procesados: " + numClientes + "\n");
                    logArea.append("Monto total recaudado: $" + String.format("%.2f", montoTotalRecaudado) + "\n");
                    
                    // Métricas por cajera
                    logArea.append("\n=== DESEMPEÑO POR CAJERA ===\n");
                    for (int i = 0; i < cajeras.size(); i++) {
                        Cajera cajera = cajeras.get(i);
                        double montoCajera = 0;
                        for (Cliente cliente : colasClientes.get(i)) {
                            montoCajera += cliente.calcularCostoTotal();
                        }
                        logArea.append(cajera.getNombreCajera() + " procesó " + colasClientes.get(i).size() + 
                                     " cliente(s) - Total recaudado: $" + String.format("%.2f", montoCajera) + "\n");
                    }
                    
                    logArea.append("=".repeat(70) + "\n");
                    btnIniciar.setEnabled(true);
                });
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
    
    /**
     * Genera un catálogo de productos aleatorios.
     */
    private List<Producto> generarCatalogoProductos(int cantidad) {
        List<Producto> catalogo = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            String nombre = NOMBRES_PRODUCTOS[random.nextInt(NOMBRES_PRODUCTOS.length)];
            double precio = 1000 + random.nextInt(14000); // Entre $1000 y $15000
            int tiempoProcesamiento = 300 + random.nextInt(2200); // Entre 300ms y 2500ms
            catalogo.add(new Producto(nombre, precio, tiempoProcesamiento));
        }
        return catalogo;
    }
    
    /**
     * Genera una lista de clientes con productos aleatorios del catálogo.
     */
    private List<Cliente> generarClientes(int numClientes, int productosPorCliente, List<Producto> catalogo) {
        List<Cliente> clientes = new ArrayList<>();
        for (int i = 0; i < numClientes; i++) {
            String nombreCliente = "Cliente " + (i + 1);
            List<ClienteProducto> productosCliente = new ArrayList<>();
            // Seleccionar líneas (producto + cantidad)
            for (int j = 0; j < productosPorCliente; j++) {
                int indiceAleatorio = random.nextInt(catalogo.size());
                Producto prod = catalogo.get(indiceAleatorio);
                int cantidad = 1 + random.nextInt(5); // Cantidad entre 1 y 5
                productosCliente.add(new ClienteProducto(prod, cantidad));
            }
            clientes.add(new Cliente(nombreCliente, productosCliente));
        }
        return clientes;
    }
    
    /**
     * Distribuye clientes equitativamente entre las colas de cajeras.
     */
    private List<List<Cliente>> distribuirClientesEnColas(List<Cliente> clientes, int numCajeras) {
        List<List<Cliente>> colas = new ArrayList<>();
        
        // Inicializar colas vacías
        for (int i = 0; i < numCajeras; i++) {
            colas.add(new ArrayList<>());
        }
        
        // Distribuir clientes de forma round-robin
        for (int i = 0; i < clientes.size(); i++) {
            int indiceCola = i % numCajeras;
            colas.get(indiceCola).add(clientes.get(i));
        }
        
        return colas;
    }

    public static void main(String[] args) {
        // Ejecutar la GUI en el hilo de despacho de eventos
        SwingUtilities.invokeLater(() -> {
            new SupermercadoApp().setVisible(true);
        });
    }
}
