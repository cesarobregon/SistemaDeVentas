package controlador;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import modelo.Caja;
import modelo.Usuario;

/**
 *
 * @author cesar
 */
public class Ctrl_Caja {

    public boolean guardar(Caja objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("insert into tb_caja values(?,?,?,?,?,?,?,?,?)");
            consulta.setInt(1, 0);//id
            consulta.setString(2, objeto.getFecha_apertura());
            consulta.setString(3, objeto.getFecha_cierre());
            consulta.setDouble(4, objeto.getMonto_inicial());
            consulta.setDouble(5, objeto.getMonto_final());
            consulta.setString(6, objeto.getUsuario_apertura());
            consulta.setString(7, objeto.getUsuario_cierre());
            consulta.setString(8, objeto.getObservaciones());
            consulta.setInt(9, objeto.getEstado());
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

            PreparedStatement consulta = cn.prepareStatement("update tb_caja set fecha_cierre = ?, monto_final= ?, observaciones = ?, usuario_cierre = ?, estado = ? WHERE id = (SELECT MAX(id) FROM tb_caja)");

            consulta.setString(1, objeto.getFecha_cierre());
            consulta.setDouble(2, objeto.getMonto_final());
            consulta.setString(3, objeto.getObservaciones());
            consulta.setString(4, objeto.getUsuario_cierre());
            consulta.setInt(5, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
                JOptionPane.showMessageDialog(null, "Caja Actualizada");
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar registro de Caja: " + e);
        }
        return respuesta;
    }
    
    public boolean ingreso_egreso_dinero(Caja objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {

            PreparedStatement consulta = cn.prepareStatement("update tb_caja set observaciones = ? WHERE id = (SELECT MAX(id) FROM tb_caja)");

            consulta.setString(1, objeto.getObservaciones());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
                JOptionPane.showMessageDialog(null, "Caja Actualizada");
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar registro de Caja: " + e);
        }
        return respuesta;
    }

    public boolean estadoCaja() {
        boolean respuesta = false;
        String sql = "select estado from tb_caja ORDER BY id DESC LIMIT 1;";
        Statement st;
        try {
            Connection cn = Conexion.conectar();
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                if (rs.getInt("estado") == 1) {
                    respuesta = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar usuario: " + e);
        }
        return respuesta;
    }

    public Caja obtenerCaja() {
        Caja caja = null;
        String sql = "select observaciones from tb_caja ORDER BY id DESC LIMIT 1";

        try (Connection cn = Conexion.conectar(); com.mysql.jdbc.PreparedStatement pst = (com.mysql.jdbc.PreparedStatement) cn.prepareStatement(sql)) {

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                caja = new Caja();
                caja.setObservaciones(rs.getString("observaciones"));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar caja: " + e.getMessage());
        }

        return caja;
    }

}
