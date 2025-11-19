/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author ADONYZZZ
 */
package com.univalle.audiovisales.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/audiovisuales";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection conectar() {
        try {
            Connection conexion = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conexión exitosa");
            return conexion;
        } catch (Exception e) {
            System.out.println("Error en conexión: " + e.getMessage());
            return null;
        }
    }
}

