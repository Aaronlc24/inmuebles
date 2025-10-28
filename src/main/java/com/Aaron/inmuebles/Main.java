package com.Aaron.inmuebles;

/*
 * autor: Aaròn Lòpez
 * fecha: 25/10/2025 version: 1.0
 * descripcion: Clase principal para probar las clases de inmuebles y mostrar sus datos.
 * */
public class Main {
    public static void main(String[] args) {
        CasaRural rural = new CasaRural(1, 120, "Vía al norte", 3, 2, 2, 50, 1200);
        rural.mostrarDatos();

        CasaConjuntoCerrado conjunto = new CasaConjuntoCerrado(2, 100, "Av. Siempre Viva 123", 3, 2, 2, 200, true);
        conjunto.mostrarDatos();

        CasaIndependiente independiente = new CasaIndependiente(3, 90, "Calle 45 #67", 2, 2, 1);
        independiente.mostrarDatos();

        Apartaestudio estudio = new Apartaestudio(4, 40, "Centro Ciudad", 150);
        estudio.mostrarDatos();

        DepartamentoFamiliar depto = new DepartamentoFamiliar(5, 85, "Av. Simon bolivar", 3, 2, 250);
        depto.mostrarDatos();

        LocalComercial local = new LocalComercial(6, 60, "Catacocha", "Calle", "El coral");
        local.mostrarDatos();

        Oficina oficina = new Oficina(7, 70, "Edificio Central", "Interno", true);
        oficina.mostrarDatos();
    }
}





