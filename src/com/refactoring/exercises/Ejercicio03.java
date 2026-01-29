package com.refactoring.exercises;

//EJERCICIO 3: Extract Constant (Extraer Constante)
//Extrae los números mágicos a constantes con nombres descriptivos

public class Ejercicio03 {

    private static final int MINIMO = 0;
	private static final int MAXIMO = 10000;
	private static final double IVA = 0.21;

	public double calcularImpuesto(double monto) {
        return monto * IVA;
    }
    
    public boolean esMontoValido(double monto) {
        return monto >= MINIMO && monto <= MAXIMO;
    }
}
