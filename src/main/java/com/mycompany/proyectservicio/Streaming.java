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

public class Streaming extends Servicio {

    private String codigo;

    public Streaming(String nombre) {
        super(nombre);
    }

    public Streaming(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public String ingresarIdentificador() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el codigo: ");
        codigo = sc.nextLine();

        return codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}
