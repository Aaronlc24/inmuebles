package com.Aaron.inmuebles;
/*
 * autor: Aaròn Lòpez
 * fecha: 25/10/2025 version: 1.0
 * descripcion: Clase que representa una oficina.
 * */

public class Oficina extends Local {
    private boolean esGobierno;

    public Oficina(int id, int area, String direccion, String tipoLocalizacion, boolean esGobierno) {
        super(id, area, direccion, tipoLocalizacion);
        this.esGobierno = esGobierno;
        calcularValorCompra(450); // Valor por m²
    }

    @Override
    public void mostrarDatos() {
        System.out.println("\n--- OFICINA ---");
        super.mostrarDatos();
        System.out.println("¿Es del gobierno?: " + (esGobierno ? "Sí" : "No"));
    }
}