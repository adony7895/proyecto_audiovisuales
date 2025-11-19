/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.univalle.audiovisuales.view;

/**
 *
 * @author ADONYZZZ
 */


import javax.swing.*;

public class LoginView extends JFrame {

    public JTextField txtUsuario = new JTextField();
    public JPasswordField txtPassword = new JPasswordField();
    public JButton btnIngresar = new JButton("Ingresar");

    public LoginView() {
        setTitle("Acceso al Sistema");
        setSize(380, 280);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblU = new JLabel("Usuario:");
        lblU.setBounds(30, 60, 100, 30);
        add(lblU);

        txtUsuario.setBounds(130, 60, 200, 30);
        add(txtUsuario);

        JLabel lblP = new JLabel("Contraseña:");
        lblP.setBounds(30, 110, 100, 30);
        add(lblP);

        txtPassword.setBounds(130, 110, 200, 30);
        add(txtPassword);

        btnIngresar.setBounds(130, 170, 200, 30);
        add(btnIngresar);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}


