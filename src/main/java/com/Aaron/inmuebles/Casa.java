package com.Aaron.inmuebles;

/*
 * autor: Aaròn Lòpez
 * fecha: 25/10/2025 version: 1.0
 * descripcion: Clase que representa una casa (urbana o rural).
 * */
// Extiende de InmuebleVivienda e incluye atributos específicos como el número de pisos.
// Es una clase abstracta ya que no se instancian casas directamente, sino sus subtipos.

public abstract class Casa extends InmuebleVivienda {
    protected int numeroPisos;

    public Casa(int id, int area, String direccion, int habitaciones, int banos, int pisos) {
        super(id, area, direccion, habitaciones, banos);
        this.numeroPisos = pisos;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Número de pisos: " + numeroPisos);
    }
}