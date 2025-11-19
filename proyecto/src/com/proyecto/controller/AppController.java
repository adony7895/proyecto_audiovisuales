/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.proyecto.controller;

/**
 *
 * @author ADONYZZZ
 */
public class AppController {
 

    private RecursosController recursosController;
    private AudiovisualesController audiovisualesController;

    public AppController() {
        recursosController = new RecursosController();
        audiovisualesController = new AudiovisualesController();
    }

    public void iniciarAplicacion() {
        System.out.println("Sistema iniciado correctamente...");
    }
}

    
    

