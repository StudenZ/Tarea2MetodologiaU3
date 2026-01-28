package com.pyme.control;

public class CalculadoraPedido {
    // Método para calcular el total con IVA (15% en Ecuador)
    public double calcularTotalConIva(double subtotal) {
        if (subtotal < 0) {
            throw new IllegalArgumentException("El subtotal no puede ser negativo");
        }
        return subtotal * 1.15;
    }

    // Método para validar stock
    public boolean hayStockSuficiente(int disponible, int pedido) {
        return disponible >= pedido && pedido > 0;
    }
}