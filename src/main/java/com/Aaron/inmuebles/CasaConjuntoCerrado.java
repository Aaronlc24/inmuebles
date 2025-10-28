package com.Aaron.inmuebles;

/*
 * autor: Aaròn Lòpez
 * fecha: 25/10/2025 version: 1.0
 * descripcion: clase que representa una casa en un conjunto cerrado.
 * */

public class CasaConjuntoCerrado extends CasaUrbana {
    private double valorAdministracion;
    private boolean tieneAreasComunes;

    // Constructor de la clase CasaConjuntoCerrado
    //hace uso del super para inicializar los atributos heredados de CasaUrbana y Casa
    public CasaConjuntoCerrado(int id, int area, String direccion, int habitaciones, int banos, int pisos, double valorAdministracion, boolean tieneAreasComunes) {
        super(id, area, direccion, habitaciones, banos, pisos);
        this.valorAdministracion = valorAdministracion;
        this.tieneAreasComunes = tieneAreasComunes;
        calcularValorCompra(350); // Valor por m²
    }

    @Override
    public void mostrarDatos() {
        System.out.println("\n--- CASA EN CONJUNTO CERRADO ---");
        super.mostrarDatos();
        System.out.println("Valor administración: $" + valorAdministracion);
        System.out.println("¿Tiene áreas comunes?: " + (tieneAreasComunes ? "Sí" : "No"));
    }
}
