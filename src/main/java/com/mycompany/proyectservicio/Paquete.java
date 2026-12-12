/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectservicio;

/**
 *
 * @author DELL
 */

public class Paquete {

    private String duracion;
    private double precio;

    public Paquete(String duracion, double precio) {
        this.duracion = duracion;
        this.precio = precio;
    }

    public double consultarPrecio() {
        return precio;
    }

    public void mostrarInformacion() {
        System.out.println("Duracion: " + duracion);
        System.out.println("Precio: " + precio);
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}

