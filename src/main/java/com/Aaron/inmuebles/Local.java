package com.Aaron.inmuebles;

/*
 * autor: Aaròn Lòpez
 * fecha: 25/10/2025 version: 1.0
 * descripcion: Clase que representa un local comercial.
 * */

// extende de inmueble porque no es vivienda sino un local comercial

public abstract class Local extends Inmueble {
    protected String tipoLocalizacion; // interno o calle

    public Local(int id, int area, String direccion, String tipoLocalizacion) {
        super(id, area, direccion);
        this.tipoLocalizacion = tipoLocalizacion;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Tipo de localización: " + tipoLocalizacion);
    }
}