package com.Aaron.inmuebles;

/*
 * autor: Aaròn Lòpez
 * fecha: 25/10/2025 version: 1.0
 * descripcion: Clase que representa una casa independiente.
 * */

public class CasaIndependiente extends CasaUrbana {
// Constructor de la clase CasaIndependiente
    // Recibe los parámetros necesarios y calcula el valor de compra
    public CasaIndependiente(int id, int area, String direccion, int habitaciones, int banos, int pisos) {
        super(id, area, direccion, habitaciones, banos, pisos);
        calcularValorCompra(400); // Valor por m²
    }

    @Override
    public void mostrarDatos() {
        System.out.println("\n--- CASA INDEPENDIENTE ---");
        super.mostrarDatos();
    }
}
