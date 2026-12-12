/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectservicio;

import java.util.logging.Level;

/**
 *
 * @author DELL
 */
import java.util.logging.Level;
import java.util.logging.Logger;

public class Loger {

    private static final Logger LOGGER =
            Logger.getLogger(Loger.class.getName());

    public static void log(Exception ex) {
        LOGGER.log(Level.SEVERE, null, ex);
    }
}
