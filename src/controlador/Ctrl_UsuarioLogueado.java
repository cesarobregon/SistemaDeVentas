/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import com.mysql.jdbc.PreparedStatement;
import conexion.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.Usuario;

/**
 *
 * @author cesar
 */
public class Ctrl_UsuarioLogueado {

    public Usuario obtenerUsuario(int idUsuario) {
        Usuario usuario = null;
        String sql = "SELECT idUsuario, nombre, apellido, usuario, telefono FROM tb_usuario WHERE idUsuario = ?";

        try (Connection cn = Conexion.conectar(); PreparedStatement pst = (PreparedStatement) cn.prepareStatement(sql)) {

            pst.setInt(1, idUsuario);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("idUsuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellido(rs.getString("apellido"));
                usuario.setUsuario(rs.getString("usuario"));
                usuario.setTelefono(rs.getString("telefono"));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar usuario: " + e.getMessage());
        }

        return usuario;
    }

}
