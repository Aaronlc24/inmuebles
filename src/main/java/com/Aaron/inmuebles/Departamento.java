package com.Aaron.inmuebles;

/*
 * autor: Aaròn Lòpez
 * fecha: 25/10/2025 version: 1.0
 * descripcion: Clase que representa un departamento.
 * */
// Extiende de InmuebleVivienda, es una clase abstracta ya que no se instancian departamentos directamente,
// sino sus subtipos como Departamento en edificio o Departamento en condominio.
public abstract class Departamento extends InmuebleVivienda {
    protected double valorAdministracion;

    public Departamento(int id, int area, String direccion, int habitaciones, int banos, double valorAdministracion) {
        super(id, area, direccion, habitaciones, banos);
        this.valorAdministracion = valorAdministracion;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Valor administración: $" + valorAdministracion);
    }
}
