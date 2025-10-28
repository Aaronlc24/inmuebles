package com.Aaron.inmuebles;

/*
 * autor: Aaròn Lòpez
 * fecha: 25/10/2025 version: 1.0
 * descripcion: Clase que representa un departamento familiar.
 * */

public class DepartamentoFamiliar extends Departamento {

    public DepartamentoFamiliar(int id, int area, String direccion, int habitaciones, int banos, double valorAdministracion) {
        super(id, area, direccion, habitaciones, banos, valorAdministracion);
        calcularValorCompra(300); // Valor por m²
    }

    @Override
    public void mostrarDatos() {
        System.out.println("\n--- DEPARTAMENTO FAMILIAR ---");
        super.mostrarDatos();
    }
}
