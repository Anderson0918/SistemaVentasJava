/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectservicio;

/**
 *
 * @author DELL
 */

public class Venta {

    private String tipo;
    private String duracion;
    private String identificador;
    private double valor;

    public Venta(String tipo, String duracion,String identificador, double valor) {

        this.tipo = tipo;
        this.duracion = duracion;
        this.identificador = identificador;
        this.valor = valor;
    }

    public void registrarVenta() {
        System.out.println("Venta registrada correctamente");
    }

    public void mostrarVenta() {

        System.out.println("Tipo: " + tipo);
        System.out.println("Duracion: " + duracion);
        System.out.println("Identificador: " + identificador);
        System.out.println("Valor: " + valor);
    }

    public String getTipo() {
        return tipo;
    }

    public String getDuracion() {
        return duracion;
    }

    public String getIdentificador() {
        return identificador;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
