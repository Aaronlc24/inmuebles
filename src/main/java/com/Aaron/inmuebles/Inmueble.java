package com.Aaron.inmuebles;
/*
 * autor: Aaròn Lòpez
 * fecha: 25/10/2025 version: 1.0
 * descripcion: Clase base para todos los tipos de inmuebles contiene
 * atributos comunes como ID, área, dirección y valor de compra.
 * */

public class Inmueble {
    protected int identificadorInmobiliario;
    protected int area;
    protected String direccion;
    protected double valorCompra;

// Constructor de la clase Inmueble
    public Inmueble(int identificadorInmobiliario, int area, String direccion) {
        this.identificadorInmobiliario = identificadorInmobiliario;
        this.area = area;
        this.direccion = direccion;
    }

    // Calcula el valor de compra según el valor por metro cuadrado
    public double calcularValorCompra(double valorMetroCuadrado) {
        this.valorCompra = area * valorMetroCuadrado;
        return this.valorCompra;
    }

    // Muestra los datos generales del inmueble
    public void mostrarDatos() {
        System.out.println("ID: " + identificadorInmobiliario);
        System.out.println("Área: " + area + " m²");
        System.out.println("Dirección: " + direccion);
        System.out.println("Valor de compra: $" + valorCompra);
    }
}