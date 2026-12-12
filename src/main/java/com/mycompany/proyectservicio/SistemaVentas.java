/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectservicio;

/**
 *
 * @author DELL
 */

import java.util.ArrayList;
import java.util.Scanner;

public class SistemaVentas {
    
    private double saldoDisponible;
    private double gananciaAcumulada;
    private ArrayList<Venta> registroVentas;

    private Scanner sc = new Scanner(System.in);
     
    public boolean registrarVenta(String tipo, String duracion,String identificador, double valor) {

    if (valor <= 0 || valor > saldoDisponible) {
        return false;
    }

    Venta venta = new Venta(tipo, duracion, identificador, valor);

    registroVentas.add(venta);

    saldoDisponible -= valor;
    gananciaAcumulada += valor;

    return true;
}

    public SistemaVentas() {
        saldoDisponible = 0;
        gananciaAcumulada = 0;
        registroVentas = new ArrayList<>();
    }

    public void realizarVenta() {

        System.out.println(" REALIZAR VENTA ");
        System.out.println("1. Internet celular");
        System.out.println("2. Streaming");

        System.out.print("Seleccione el servicio: ");
        int opcion = Integer.parseInt(sc.nextLine());

        Servicio servicio;

        if (opcion == 1) {
            servicio = new InternetCelular("Internet celular");
        } else if (opcion == 2) {
            servicio = new Streaming("Streaming");
        } else {
            System.out.println("Opcion incorrecta");
            return;
        }

        String identificador = servicio.ingresarIdentificador();

        System.out.print("Ingrese la duracion: ");
        String duracion = sc.nextLine();

        System.out.print("Ingrese el valor de la venta: ");
        double valor = Double.parseDouble(sc.nextLine());

        if (valor <= 0) {
            System.out.println("El valor debe ser mayor que cero");
            return;
        }

        if (valor > saldoDisponible) {
            System.out.println("Saldo insuficiente");
            return;
        }

        Venta venta = new Venta(
            servicio.getNombre(),
            duracion,
            identificador,
            valor
        );

        registroVentas.add(venta);

        saldoDisponible -= valor;
        gananciaAcumulada += valor;

        venta.registrarVenta();

        System.out.println("Venta realizada correctamente");
    }

    public void recargaSaldo(double monto) {

        if (monto > 0) {
            saldoDisponible += monto;
            System.out.println("Recarga realizada correctamente");
        } else {
            System.out.println("Monto no valido");
        }
    }

    public void consultarEstadoFinanciero() {

    System.out.println("\nESTADO FINANCIERO");
    System.out.println("Saldo disponible: " + saldoDisponible);
    System.out.println("Ganancia acumulada: " + gananciaAcumulada);
    }

    public void consultarRegistroVentas() {

    System.out.println("\nREGISTRO DE VENTAS");

    if (registroVentas.isEmpty()) {
    System.out.println("No hay ventas registradas");
    } else {
    for (int i = 0; i < registroVentas.size(); i++) {

    System.out.println("\nVenta numero " + (i + 1));
     registroVentas.get(i).mostrarVenta();
        }
      }
    }

    public void mostrarMenu() {

        int opcion;

        do {
        System.out.println("\n SISTEMA DE VENTAS ");
        System.out.println("1. Realizar venta");
        System.out.println("2. Recargar saldo");
        System.out.println("3. Consultar estado financiero");
        System.out.println("4. Consultar registro de ventas");
        System.out.println("5. Salir");

        System.out.print("Seleccione una opcion: ");
        opcion = Integer.parseInt(sc.nextLine());

        switch (opcion) {

        case 1:
        realizarVenta();
        break;

        case 2:
        System.out.print("Ingrese el monto: ");
        double monto = Double.parseDouble(sc.nextLine());
        recargaSaldo(monto);
        break;

        case 3:
        consultarEstadoFinanciero();
        break;

        case 4:
        consultarRegistroVentas();
        break;

        case 5:
        System.out.println("Saliendo del sistema...");
        break;

        default:
        System.out.println("Opcion incorrecta");
        }

        } while (opcion != 5);
    }

    public double getSaldoDisponible() {
        return saldoDisponible;
    }

    public void setSaldoDisponible(double saldoDisponible) {
        this.saldoDisponible = saldoDisponible;
    }

    public double getGananciaAcumulada() {
        return gananciaAcumulada;
    }

    public void setGananciaAcumulada(double gananciaAcumulada) {
        this.gananciaAcumulada = gananciaAcumulada;
    }

    public ArrayList<Venta> getRegistroVentas() {
        return registroVentas;
    }
}
