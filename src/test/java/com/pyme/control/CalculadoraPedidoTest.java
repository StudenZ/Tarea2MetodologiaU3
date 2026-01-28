package com.pyme.control;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraPedidoTest {

    public CalculadoraPedidoTest() {
    }

    @Test
    public void testCalcularTotalConIva() {
        System.out.println("Ejecutando: calcularTotalConIva");
        double subtotal = 100.0; // Valor de prueba
        CalculadoraPedido instance = new CalculadoraPedido();
        double expResult = 115.0; // Resultado esperado (100 + 15% IVA)
        double result = instance.calcularTotalConIva(subtotal);
        assertEquals(expResult, result, 0.01);
    }

    @Test
    public void testHayStockSuficiente() {
        System.out.println("Ejecutando: hayStockSuficiente");
        int disponible = 10;
        int pedido = 5;
        CalculadoraPedido instance = new CalculadoraPedido();
        boolean expResult = true; // 10 es mayor que 5, debe ser true
        boolean result = instance.hayStockSuficiente(disponible, pedido);
        assertEquals(expResult, result);
    }
}