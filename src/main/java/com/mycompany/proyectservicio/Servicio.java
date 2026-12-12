/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectservicio;

/**
 *
 * @author DELL
 */


public abstract class Servicio {

    protected String nombre;
    protected double precio;

    public Servicio() {

    }

    public Servicio(String nombre) {
        this.nombre = nombre;
    }

    public Servicio(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void mostrarPaquetes() {
        System.out.println("Paquetes disponibles");
    }

    public abstract String ingresarIdentificador();

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}

