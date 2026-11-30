/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.ada5_construccion;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author pootb
 */
public class GestorInventarioTest {
    
    public GestorInventarioTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of calcularPrecioFinal method, of class GestorInventario.
     */
    @Test
    public void testCalcularPrecioFinal() {
        System.out.println("calcularPrecioFinal");
        double precioBase = 0.0;
        double porcentajeDescuento = 0.0;
        boolean esClienteFrecuente = false;
        GestorInventario instance = new GestorInventario();
        double expResult = 0.0;
        double result = instance.calcularPrecioFinal(precioBase, porcentajeDescuento, esClienteFrecuente);
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of hayStockSuficiente method, of class GestorInventario.
     */
    @Test
    public void testHayStockSuficiente() {
        System.out.println("hayStockSuficiente");
        int stockActual = 0;
        int cantidadSolicitada = 0;
        GestorInventario instance = new GestorInventario();
        boolean expResult = false;
        boolean result = instance.hayStockSuficiente(stockActual, cantidadSolicitada);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of generarCodigoLote method, of class GestorInventario.
     */
    @Test
    public void testGenerarCodigoLote() {
        System.out.println("generarCodigoLote");
        String categoria = "";
        int numero = 0;
        GestorInventario instance = new GestorInventario();
        String expResult = "";
        String result = instance.generarCodigoLote(categoria, numero);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
