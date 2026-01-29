package com.refactoring.exercises;

//EJERCICIO 5: Extract Local Variable (Extraer Variable Local)
//Extrae las subexpresiones complejas a variables locales

public class Ejercicio05 {

    public double calcularPrecioFinal(double precioBase, double tasaImpuesto, double descuento) {
        double Var = 1 + tasaImpuesto;
		double Var2 = 1 - descuento;
		double Var3 = precioBase * Var;
		double Var4 = Var3 * Var2;
		return Var4;
    }
}
