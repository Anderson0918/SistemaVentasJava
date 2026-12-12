/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectservicio;

/**
 *
 * @author DELL
 */


import java.util.Scanner;

public class InternetCelular extends Servicio {

    private String telefono;

    public InternetCelular(String nombre) {
        super(nombre);
    }

    public InternetCelular(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public String ingresarIdentificador() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el telefono: ");
        telefono = sc.nextLine();

        return telefono;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
