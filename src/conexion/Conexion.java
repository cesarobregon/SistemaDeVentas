package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author cesar
 */
public class Conexion {

    //conexion local
    public static Connection conectar() {

        try {
            Connection cn = DriverManager.getConnection("jdbc:mysql://localhost/bd_sistema_ventas", "cesarobregon", "cesarphp");
            return cn;

        } catch (SQLException e) {
            System.out.println("Error en la conexion Local, " + e);
            JOptionPane.showMessageDialog(null, "Error en la Conexion: " + e);
        }
        return null;

    }

}
