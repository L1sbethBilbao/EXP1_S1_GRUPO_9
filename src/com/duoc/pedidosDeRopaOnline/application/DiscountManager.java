package com.duoc.pedidosDeRopaOnline.application;
/// /lisbeth_bilbao_01
/**
 * Clase que implementa el patrón Singleton para la gestión de descuentos.
 * <p>
 * Garantiza que solo exista una única instancia de la clase en toda la aplicación.
 * Ofrece un método para aplicar un porcentaje de descuento sobre un precio,
 * validando que los parámetros sean correctos.
 * </p>
 */
public class DiscountManager {

    //  1 Instancia única: privada, estática y final (criterio de la pauta)
    private static final DiscountManager instance = new DiscountManager();

    // 2 Constructor privado: evita que otros hagan "new Singleton()"
    private DiscountManager() {
        // Aquí podrías inicializar datos si fuera necesario
    }

    // 3 Método público y estático que devuelve la única instancia
    public static DiscountManager getInstance() {
        return instance;
    }


    /**
     * 4 Aplica un porcentaje de descuento a un precio dado.
     *
     * @param precio el precio original del producto (debe ser mayor o igual a 0).
     * @param porcentajeDescuento el porcentaje de descuento a aplicar (entre 0 y 100 inclusive).
     * @return el precio final con el descuento aplicado.
     * @throws IllegalArgumentException si el precio es negativo o si el porcentaje
     *         está fuera del rango [0, 100].
     */
    public double aplicarDescuento(double precio, double porcentajeDescuento) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo: " + precio);
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El porcentaje debe estar entre 0 y 100: " + porcentajeDescuento);
        }
        return precio - (precio * porcentajeDescuento / 100);
    }
}