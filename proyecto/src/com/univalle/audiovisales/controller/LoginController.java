/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.univalle.audiovisales.controller;

/**
 *
 * @author ADONYZZZ
 */


import com.univalle.audiovisuales.model.dao.UsuarioDAO;
import com.univalle.audiovisuales.view.LoginView;
import com.univalle.audiovisuales.model.Usuario;

import javax.swing.*;

public class LoginController {

    private LoginView vista;
    private UsuarioDAO usuarioDAO;

    public LoginController(LoginView vista) {
        this.vista = vista;
        this.usuarioDAO = new UsuarioDAO();

        initController();
    }

    private void initController() {
        vista.btnIngresar.addActionListener(e -> validarLogin());
    }

    private void validarLogin() {
        String user = vista.txtUsuario.getText();
        String pass = String.valueOf(vista.txtPassword.getPassword());

        Usuario u = usuarioDAO.login(user, pass);

        if (u != null) {
            JOptionPane.showMessageDialog(null, "Bienvenido " + u.getUsuario());
            // Aquí abrirías el dashboard
        } else {
            JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
        }
    }
}

