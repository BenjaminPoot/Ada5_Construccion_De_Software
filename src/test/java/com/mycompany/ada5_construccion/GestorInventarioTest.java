/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.ada5_construccion;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author pootb
 */
public class GestorInventarioTest {

    private GestorInventario instance;

    @BeforeEach
    public void setUp() {
        instance = new GestorInventario();
    }

    @Test
    public void testCalcularPrecioFinal_CasoNormal() {
        // Arrange
        double precioBase = 200.0;
        double porcentajeDescuento = 10.0;

        // Act
        double resultadoRegular = instance.calcularPrecioFinal(precioBase, porcentajeDescuento, false);
        double resultadoFrecuente = instance.calcularPrecioFinal(precioBase, porcentajeDescuento, true);

        // Assert
        assertEquals(180.0, resultadoRegular, 0.001);
        assertEquals(171.0, resultadoFrecuente, 0.001);
    }

    @Test
    public void testCalcularPrecioFinal_LimitesDescuentoCeroYCien() {
        // Arrange
        double precioBase = 150.0;

        // Act
        double sinDescuento = instance.calcularPrecioFinal(precioBase, 0.0, false);
        double descuentoTotal = instance.calcularPrecioFinal(precioBase, 100.0, true);

        // Assert
        assertEquals(150.0, sinDescuento, 0.001);
        assertEquals(0.0, descuentoTotal, 0.001);
    }

    @Test
    public void testCalcularPrecioFinal_EntradasInvalidas() {
        // Arrange
        double precioNegativo = -50.0;
        double descuentoNegativo = -10.0;
        double descuentoMayorACien = 120.0;

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () ->
                instance.calcularPrecioFinal(precioNegativo, 10.0, false));
        assertThrows(IllegalArgumentException.class, () ->
                instance.calcularPrecioFinal(100.0, descuentoNegativo, false));
        assertThrows(IllegalArgumentException.class, () ->
                instance.calcularPrecioFinal(100.0, descuentoMayorACien, true));
    }

    @Test
    public void testHayStockSuficiente_StockDisponibleYExacto() {
        // Arrange
        int stockActual = 10;

        // Act
        boolean resultadoMayor = instance.hayStockSuficiente(stockActual, 4);
        boolean resultadoExacto = instance.hayStockSuficiente(stockActual, 10);

        // Assert
        assertTrue(resultadoMayor);
        assertTrue(resultadoExacto);
    }

    @Test
    public void testHayStockSuficiente_StockInsuficienteOInvalido() {
        // Arrange
        int stockActual = 5;

        // Act
        boolean resultadoInsuficiente = instance.hayStockSuficiente(stockActual, 8);
        boolean resultadoStockNegativo = instance.hayStockSuficiente(-1, 3);
        boolean resultadoCantidadCero = instance.hayStockSuficiente(stockActual, 0);

        // Assert
        assertFalse(resultadoInsuficiente);
        assertFalse(resultadoStockNegativo);
        assertFalse(resultadoCantidadCero);
    }

    @Test
    public void testGenerarCodigoLote_CasoNormal() {
        // Arrange
        String categoria = "  electronica ";
        int numero = 25;

        // Act
        String result = instance.generarCodigoLote(categoria, numero);

        // Assert
        assertEquals("ELECTRONICA-25", result);
    }

    @Test
    public void testGenerarCodigoLote_CategoriaNulaOVacia() {
        // Arrange
        String categoriaVacia = "";
        String categoriaBlanco = "   ";

        // Act
        String resultNulo = instance.generarCodigoLote(null, 10);
        String resultVacio = instance.generarCodigoLote(categoriaVacia, 10);
        String resultBlanco = instance.generarCodigoLote(categoriaBlanco, 10);

        // Assert
        assertNull(resultNulo);
        assertNull(resultVacio);
        assertNull(resultBlanco);
    }

    @Test
    public void testGenerarCodigoLote_NumeroCeroONegativo() {
        // Arrange
        String categoria = "ROPA";

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () ->
                instance.generarCodigoLote(categoria, 0));
        assertThrows(IllegalArgumentException.class, () ->
                instance.generarCodigoLote(categoria, -5));
    }
}
