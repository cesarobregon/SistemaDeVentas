package controlador;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import modelo.Producto;

/**
 *
 * @author Edison Zambrano - © Programador Fantasma
 */
public class Ctrl_Producto {

    /**
     * ********************************************************************
     * metodo para consultar si el producto ya esta registrado en la BBDD
     * ********************************************************************
     */
    public boolean existeProducto(String producto) {
        boolean respuesta = false;
        String sql = "select nombre from tb_producto where nombre = '" + producto + "';";
        Statement st;

        try {
            Connection cn = Conexion.conectar();
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                respuesta = true;
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar producto: " + e);
        }
        return respuesta;
    }

    /**
     * **************************************************
     * metodo para guardar un nuevo producto
     * **************************************************
     */
    public boolean guardar(Producto objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("insert into tb_producto values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
            consulta.setString(1, objeto.getIdProducto());//id
            consulta.setString(2, objeto.getNombre());
            consulta.setString(3, objeto.getDescripcion());
            consulta.setString(4, objeto.getMarca());
            consulta.setInt(5, objeto.getCategoria());
            consulta.setDouble(6, objeto.getPrecio());
            consulta.setString(7, objeto.getUnidadVenta());
            consulta.setInt(8, objeto.getPlu());
            consulta.setInt(9, objeto.getPesable());
            consulta.setInt(10, objeto.getProveedor());
            consulta.setInt(11, objeto.getPorcentajeIva());
            consulta.setInt(12, objeto.getStockActual());
            consulta.setInt(13, objeto.getStockMinimo());
            consulta.setDouble(14, objeto.getCostoLista());
            consulta.setString(15, objeto.getBonificacion());
            consulta.setDouble(16, objeto.getCostoNeto());
            consulta.setDouble(17, objeto.getCostoxunidad());
            consulta.setDouble(18, objeto.getGanancia());
            consulta.setString(19, objeto.getRentas());
            consulta.setString(20, objeto.getOtroImpuesto());
            consulta.setDouble(21, objeto.getPrecioxunidad());
            consulta.setInt(22, objeto.getEstado());
            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al guardar producto: " + e);
        }
        return respuesta;
    }

    /**
     * **************************************************
     * metodo para actualizar un producto
     * **************************************************
     */
    public boolean actualizar(Producto objeto, String idProducto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {

            PreparedStatement consulta = cn.prepareStatement(
                    "UPDATE `tb_producto` SET `nombre` = ?, `descripcion` = ?, `marca` = ?,"
                    + " `idCategoria` = ?, `precio` = ?, `unidad_venta` = ?, `plu` = ?, "
                    + "`pesable` = ?, `proveedor` = ?, `porcentajeIva` = ?, `stock_actual` = ?,"
                    + " `stock_minimo` = ?, `costo_lista` = ?, `bonificacion` = ?, "
                    + "`costo_neto` = ?, `costo_netoxunidad` = ?, `ganancia` = ?, `rentas` = ?,"
                    + " `otro_impuesto` = ?, `precioxunidad` = ?, `estado` = ? "
                    + " WHERE `codigo` = " + idProducto + ";"
            );

            //UPDATE tb_producto SET nombre = Fanta, descripcion = '3 Litros', marca = Coca Cola, idCategoria = 7, precio = 3000.00, unidad_venta = KGS, plu = 1, pesable = 1, proveedor = 2, porcentajeIva = 0, stock_actual = 104, stock_minimo = 10, costo_lista = 0, bonificacion =- , costo_neto = 0, costo_netoxunidad = 0, ganancia = 0, rentas = -, otro_impuesto = -, precioxunidad = 0, estado = 1 WHERE codigo = 2;
            // mismos setters y orden que en guardar
            consulta.setString(1, objeto.getNombre());
            consulta.setString(2, objeto.getDescripcion());
            consulta.setString(3, objeto.getMarca());
            consulta.setInt(4, objeto.getCategoria());
            consulta.setDouble(5, objeto.getPrecio());
            consulta.setString(6, objeto.getUnidadVenta());
            consulta.setInt(7, objeto.getPlu());
            consulta.setInt(8, objeto.getPesable());
            consulta.setInt(9, objeto.getProveedor());
            consulta.setInt(10, objeto.getPorcentajeIva());
            consulta.setInt(11, objeto.getStockActual());
            consulta.setInt(12, objeto.getStockMinimo());
            consulta.setDouble(13, objeto.getCostoLista());
            consulta.setString(14, objeto.getBonificacion());
            consulta.setDouble(15, objeto.getCostoNeto());
            consulta.setDouble(16, objeto.getCostoxunidad());
            consulta.setDouble(17, objeto.getGanancia());
            consulta.setString(18, objeto.getRentas());
            consulta.setString(19, objeto.getOtroImpuesto());
            consulta.setDouble(20, objeto.getPrecioxunidad());
            consulta.setInt(21, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar producto: " + e.getMessage());
        }
        return respuesta;
    }

    /**
     * **************************************************
     * metodo para eliminar un producto
     * **************************************************
     */
    public boolean eliminar(String idProducto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement(
                    "delete from tb_producto where codigo ='" + idProducto + "'");
            consulta.executeUpdate();

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al eliminar producto: " + e);
        }
        return respuesta;
    }

    /**
     * **************************************************
     * metodo para actualizar stock un producto
     * **************************************************
     */
    public boolean actualizarStock(Producto object, String codProducto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("update tb_producto set cantidad=? where codigo ='" + codProducto + "'");
            consulta.setInt(1, object.getStockActual());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar stock del producto: " + e);
        }
        return respuesta;
    }

    public Producto buscarPorCodigo(String codigo) {

        Producto p = null;
        String sql = "SELECT * FROM tb_producto WHERE codigo = ?";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new Producto();
                p.setIdProducto(rs.getString("codigo"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStockActual(rs.getInt("stock"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }

}
