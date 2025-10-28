package com.Aaron.inmuebles;

/*
 * autor: Aaròn Lòpez
 * fecha: 25/10/2025 version: 1.0
 * descripcion: Clase que representa un local comercial.
 * */

public class LocalComercial extends Local {
    private String centroComercial;

    public LocalComercial(int id, int area, String direccion, String tipoLocalizacion, String centroComercial) {
        super(id, area, direccion, tipoLocalizacion);
        this.centroComercial = centroComercial;
        calcularValorCompra(400); // Valor por m²
    }

    @Override
    public void mostrarDatos() {
        System.out.println("\n--- LOCAL COMERCIAL ---");
        super.mostrarDatos();
        System.out.println("Centro comercial: " + centroComercial);
    }
}