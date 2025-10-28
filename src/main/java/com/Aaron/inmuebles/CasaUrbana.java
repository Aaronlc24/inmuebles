package com.Aaron.inmuebles;
/*
 * autor: Aaròn Lòpez
 * fecha: 25/10/2025 version: 1.0
 * descripcion: Clase que representa una casa urbana con atributos específicos.
 * */

// Extiende de Casa, es una clase abstracta ya que no se instancian casas urbanas directamente,
// sino sus subtipos como Casa en ciudad o Casa en suburbio.

public abstract class CasaUrbana extends Casa {
    public CasaUrbana(int id, int area, String direccion, int habitaciones, int banos, int pisos) {
        super(id, area, direccion, habitaciones, banos, pisos);
    }
}
