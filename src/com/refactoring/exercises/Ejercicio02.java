package com.refactoring.exercises;

public class Ejercicio02 {

    public double procesarCompra(double precio, int cantidad, boolean esClienteVIP) {
        double total = precio * cantidad;
        return aplicarDescuentoVIP(total, esClienteVIP);
    }

    private double aplicarDescuentoVIP(double total, boolean esClienteVIP) {
        if (esClienteVIP) {
            return total - (total * 0.15);
        }
        return total;
    }
}
