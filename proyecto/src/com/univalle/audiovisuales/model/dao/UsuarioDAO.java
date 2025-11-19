/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.univalle.audiovisuales.model.dao;

/**
 *
 * @author ADONYZZZ
 */

import com.univalle.audiovisuales.database.ConexionBD;
import com.univalle.audiovisuales.model.Usuario;
import java.sql.*;

public class UsuarioDAO {

    public Usuario login(String usuario, String password) {

        Usuario user = null;

        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND password = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new Usuario(
                        rs.getInt("id"),
                        rs.getString("usuario"),
                        rs.getString("password"),
                        rs.getString("rol")
                );
            }

        } catch (Exception e) {
            System.out.println("Error login: " + e.getMessage());
        }

        return user;
    }
}
