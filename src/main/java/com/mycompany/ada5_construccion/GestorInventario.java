/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ada5_construccion;

/**
 *
 * @author pootb
 */

/**
 * Gestiona las operaciones centrales de cálculo de precios, verificación de
 * existencias e identificación de lotes dentro del sistema de inventario.
 * <p>
 * Centraliza las reglas de negocio para garantizar la integridad financiera en
 * los descuentos aplicados, evitar rechazos erróneos cuando el inventario se
 * agota por completo y estandarizar la trazabilidad de los productos ingresados.
 * </p>
 *
 * @author Angel Benjamin Pat Poot
 * @version 1.0
 */
public class GestorInventario {

    /**
     * Calcula el importe final de un producto aplicando primero el descuento
     * promocional base y, si corresponde, un beneficio adicional por fidelidad.
     * <p>
     * El descuento del 5% para clientes frecuentes se calcula sobre el subtotal
     * ya rebajado (de forma secuencial y no aditiva) para proteger el margen de
     * ganancia en promociones altas. Asimismo, se restringen valores negativos o
     * porcentajes fuera de rango para evitar alteraciones indebidas en el cobro.
     * </p>
     *
     * @param precioBase          Precio unitario original del producto; debe ser
     *                            mayor o igual a cero.
     * @param porcentajeDescuento Porcentaje de rebaja promocional a aplicar,
     *                            expresado en un rango válido de 0 a 100.
     * @param esClienteFrecuente  {@code true} si el comprador cuenta con membresía
     *                            de cliente frecuente para recibir el 5% extra;
     *                            {@code false} en caso contrario.
     * @return El monto total a pagar después de aplicar los descuentos vigentes.
     * @throws IllegalArgumentException Si {@code precioBase} es negativo o si
     *                                  {@code porcentajeDescuento} es menor a 0
     *                                  o mayor a 100.
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El porcentaje de descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Verifica si las existencias disponibles cubren una solicitud de salida o venta.
     * <p>
     * Permite surtir pedidos que consuman exactamente la totalidad del inventario
     * restante ({@code stockActual == cantidadSolicitada}) para evitar bloquear
     * la venta de las últimas unidades disponibles, rechazando únicamente valores
     * de inventario negativos o solicitudes nulas/negativas.
     * </p>
     *
     * @param stockActual        Cantidad física de unidades disponibles en almacén.
     * @param cantidadSolicitada Número de unidades requeridas en la operación;
     *                           debe ser estrictamente mayor a cero.
     * @return {@code true} si el inventario es válido y alcanza para cubrir la
     *         cantidad solicitada; {@code false} si el stock es insuficiente o
     *         algún parámetro de entrada es inválido.
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera un identificador estandarizado de lote combinando la categoría
     * normalizada y un número consecutivo positivo.
     * <p>
     * Elimina espacios innecesarios y convierte la categoría a mayúsculas para
     * mantener uniformidad en las búsquedas del catálogo. Si no se proporciona
     * una categoría válida retorna {@code null} para indicar ausencia de datos,
     * mientras que los consecutivos menores o iguales a cero se rechazan para
     * preservar la unicidad de registro.
     * </p>
     *
     * @param categoria Nombre o clave de la categoría del producto.
     * @param numero    Número consecutivo del lote; debe ser mayor a cero.
     * @return Una cadena con el formato {@code CATEGORIA-NUMERO}, o {@code null}
     *         si {@code categoria} es nula o contiene únicamente espacios en blanco.
     * @throws IllegalArgumentException Si {@code numero} es menor o igual a cero.
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de lote debe ser mayor a cero");
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
