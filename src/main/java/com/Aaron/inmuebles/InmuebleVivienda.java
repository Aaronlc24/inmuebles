package com.Aaron.inmuebles;

/*
 * autor: Aaròn Lòpez
 * fecha: 25/10/2025 version: 1.0
 * descripcion: Clase abstracta que representa inmuebles destinados a vivienda.
 * */

public abstract class InmuebleVivienda extends Inmueble {
    protected int numeroHabitaciones;
    protected int numeroBanos;

    // Constructor de la clase InmuebleVivienda
    public InmuebleVivienda(int id, int area, String direccion, int habitaciones, int banos) {
        super(id, area, direccion);
        this.numeroHabitaciones = habitaciones;
        this.numeroBanos = banos;
    }
// Muestra los datos específicos del inmueble de vivienda
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Habitaciones: " + numeroHabitaciones);
        System.out.println("Baños: " + numeroBanos);
    }
}
