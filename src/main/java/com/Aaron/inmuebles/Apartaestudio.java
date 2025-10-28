package com.Aaron.inmuebles;

/*
 * autor: Aaròn Lòpez
 * fecha: 25/10/2025 version: 1.0
 * descripcion: Clase que representa un apartaestudio.
 * */

public class Apartaestudio extends Departamento {

    // Constructor de la clase Apartaestudio
    // Recibe los parámetros necesarios y calcula el valor de compra
    public Apartaestudio(int id, int area, String direccion, double valorAdministracion) {
        super(id, area, direccion, 1, 1, valorAdministracion); // Siempre una habitación y un baño
        calcularValorCompra(200); // Valor por m²
    }

    @Override
    public void mostrarDatos() {
        System.out.println("\n--- APARTAESTUDIO ---");
        super.mostrarDatos();
    }
}
