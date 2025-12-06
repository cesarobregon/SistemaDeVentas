/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import modelo.Caja;

/**
 *
 * @author cesar
 */
public class Ctrl_Caja {
    
    public boolean guardar(Caja objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("insert into tb_caja values(?,?,?,?,?,?,?,?)");
            consulta.setInt(1, 0);//id
            consulta.setString(2, objeto.getFecha_apertura());
            consulta.setDouble(3, objeto.getMonto_inicial());
            consulta.setString(4, objeto.getFecha_cierre());
            consulta.setDouble(5, objeto.getMonto_final());
            consulta.setString(6, objeto.getObservaciones());
            consulta.setInt(7, objeto.getUsuario_id());
            consulta.setInt(8, objeto.getEstado());
            if (consulta.executeUpdate() > 0) {
                respuesta = true;
                JOptionPane.showMessageDialog(null, "Caja Abierta");
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al guardar Registro de Caja: " + e);
        }
        return respuesta;
    }
    
    public boolean actualizar(Caja objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {

            PreparedStatement consulta = cn.prepareStatement("update tb_caja set fecha_cierre = ?, monto_final= ?, observaciones = ?, estado = ? WHERE id = (SELECT MAX(id) FROM tb_caja)");
            
            consulta.setString(1, objeto.getFecha_cierre());
            consulta.setDouble(2, objeto.getMonto_final());
            consulta.setString(3, objeto.getObservaciones());
            consulta.setInt(4, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
                JOptionPane.showMessageDialog(null, "Caja Cerrada");
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar registro de Caja: " + e);
        }
        return respuesta;
    }
    
    
    
}
