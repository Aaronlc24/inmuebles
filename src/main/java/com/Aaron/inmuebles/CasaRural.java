package com.Aaron.inmuebles;

/*
 * autor: Aaròn Lòpez
 * fecha: 25/10/2025 version: 1.0
 * descripcion: Clase que representa una casa rural con distancia de la ciudad.
 * */

public class CasaRural extends Casa {
    private int distanciaCapital;
    private int altitud;

// Constructor de la clase CasaRural
    public CasaRural(int id, int area, String direccion, int habitaciones, int banos, int pisos, int distancia, int altitud) {
        super(id, area, direccion, habitaciones, banos, pisos);
        this.distanciaCapital = distancia;
        this.altitud = altitud;
        calcularValorCompra(200); // Valor por m² de casa rural
    }
// Muestra los datos específicos de la casa rural
    @Override
    public void mostrarDatos() {
        System.out.println("\n--- CASA RURAL ---");
        super.mostrarDatos();
        System.out.println("Distancia a la capital: " + distanciaCapital + " km");
        System.out.println("Altitud: " + altitud + " msnm");
    }
}