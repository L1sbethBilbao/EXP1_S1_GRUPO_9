package com.duoc.pedidosDeRopaOnline.application;
/// lisbeth_bilbao_01
import java.text.NumberFormat;
import java.util.Locale;

/**
 * Clase principal de la aplicación.
 * <p>
 * Contiene el método main que demuestra el funcionamiento del patrón Singleton
 * implementado en {@link DiscountManager}, aplicando distintos descuentos
 * y verificando que solo existe una única instancia de la clase.
 * </p>
 */
public class Main {

    private static final NumberFormat CLP =
            NumberFormat.getCurrencyInstance(new Locale("es", "CL"));


    /**
     * Punto de entrada de la aplicación.
     * <p>
     * Obtiene la instancia única de {@link DiscountManager}, aplica
     * descuentos a varios precios de ejemplo (incluyendo casos borde e inválidos),
     * y muestra los resultados formateados en pesos chilenos.
     * También verifica que la instancia de {@link DiscountManager} es siempre la misma.
     * </p>
     *
     * @param args argumentos de línea de comando (no utilizados en este programa).
     */
    public static void main(String[] args) {
        // Única instancia (Singleton)
        DiscountManager gestor = DiscountManager.getInstance();

        // Demostración base
        demo(gestor, 100.0, 15.0);

        System.out.println("\n— Casos borde —");
        demo(gestor, 100.0, 0.0);    // sin descuento
        demo(gestor, 100.0, 100.0);  // 100% descuento
        demo(gestor, 0.0, 50.0);     // precio cero

        System.out.println("\n— Casos inválidos (manejados con try/catch) —");
        tryDemo(gestor, -10.0, 20.0);  // precio negativo
        tryDemo(gestor, 50.0, -5.0);   // % negativo
        tryDemo(gestor, 50.0, 120.0);  // % > 100

        // Evidencia del patrón Singleton
        DiscountManager a = DiscountManager.getInstance();
        DiscountManager b = DiscountManager.getInstance();
        System.out.println("\n¿Misma instancia? " + (a == b));
        System.out.println("Hash a: " + System.identityHashCode(a));
        System.out.println("Hash b: " + System.identityHashCode(b));
    }

    /**
     * Método auxiliar que aplica un descuento válido y muestra los resultados.
     *
     * @param gestor la instancia única de {@link DiscountManager}.
     * @param precio el precio original del producto.
     * @param porcentaje el porcentaje de descuento a aplicar.
     */
    private static void demo(DiscountManager gestor, double precio, double porcentaje) {
        double precioFinal = gestor.aplicarDescuento(precio, porcentaje);
        System.out.println(
                "Precio: " + CLP.format(precio) +
                        " | Descuento: " + porcentaje + "%" +
                        " → Final: " + CLP.format(precioFinal)
        );
    }

    /**
     * Método auxiliar que intenta aplicar un descuento y captura excepciones
     * en caso de valores inválidos.
     *
     * @param gestor la instancia única de {@link DiscountManager}.
     * @param precio el precio original del producto.
     * @param porcentaje el porcentaje de descuento a aplicar.
     */
    private static void tryDemo(DiscountManager gestor, double precio, double porcentaje) {
        try {
            demo(gestor, precio, porcentaje);
        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Error con precio=" + precio + ", porcentaje=" + porcentaje + " → " + e.getMessage()
            );
        }
    }
}
