# Simulación de Cobro en Supermercado (Concurrencia en Java)

Este proyecto es una simulación del proceso de cobro en un supermercado utilizando **hilos (Threads)** en Java. El objetivo es demostrar cómo la programación concurrente puede agilizar procesos que de otra manera serían secuenciales.

## 📋 Descripción

El software simula un escenario donde múltiples cajeras atienden a diferentes clientes simultáneamente. Cada cajera procesa una lista de productos, donde cada producto tiene un precio y un tiempo de procesamiento simulado.

### Características Principales
- **Modelo de Clases**: `Producto`, `ClienteProducto`, `Cliente` y `Cajera`.
- **Concurrencia**: Uso de la clase `Thread` para simular cajeras trabajando en paralelo.
- **Interfaz Gráfica**: Implementada con **Java Swing** para visualizar el proceso en tiempo real.
- **Logs Detallados**: Muestra el progreso de cada producto y los tiempos de ejecución.

## 🚀 Cómo Ejecutar

### Requisitos
- Java Development Kit (JDK) 8 o superior.
- Un IDE (IntelliJ IDEA, Eclipse, NetBeans) o terminal.

### Pasos
1. **Clonar o descargar** el proyecto.
2. Abrir el proyecto en tu IDE favorito.
3. Navegar a la clase principal: `src/Main/SupermercadoApp.java`.
4. Ejecutar el método `main`.
5. En la ventana que aparece, hacer clic en el botón **"Iniciar Cobro"**.

## 🧵 Explicación de la Concurrencia

En este proyecto, la clase `Cajera` extiende de `Thread`. Esto permite que cada instancia de `Cajera` se ejecute en su propio hilo de ejecución.

- **Secuencial (Sin hilos)**: Si tuviéramos una sola cajera, tendría que terminar con el Cliente 1 antes de empezar con el Cliente 2. El tiempo total sería la suma de los tiempos de ambos clientes.
- **Concurrente (Con hilos)**: Al usar hilos, la Cajera 1 y la Cajera 2 pueden procesar productos al mismo tiempo. El tiempo total de la simulación será aproximadamente igual al tiempo del cliente que más tarda, no la suma de ambos.

El método `Thread.sleep(ms)` se utiliza para simular el tiempo que tarda la cajera en pasar un producto por el escáner.

## 📄 Ejemplo de Salida

```text
La cajera Cajera 1 COMIENZA a procesar la compra del cliente Juan en el tiempo: 0seg
La cajera Cajera 2 COMIENZA a procesar la compra del cliente Maria en el tiempo: 0seg
Procesado el producto Pan -> Precio: 2000.0 -> Tiempo: 500ms -> Tiempo total: 0seg
Procesado el producto Leche -> Precio: 5000.0 -> Tiempo: 1000ms -> Tiempo total: 1seg
...
La cajera Cajera 1 HA TERMINADO de procesar Juan EN EL TIEMPO: 2seg
Costo total del cliente Juan: $7000.0
-------------------------------------------------------------------
```

## 📦 Estructura del Proyecto

```
/src
  /model
    Producto.java
    ClienteProducto.java
    Cliente.java
  /service
    Cajera.java
  /Main
    SupermercadoApp.java
```

---
Desarrollado para el caso de estudio de la IUDigital de Antioquia.
