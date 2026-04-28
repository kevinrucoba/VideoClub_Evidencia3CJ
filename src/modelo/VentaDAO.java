/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author vin_r
 */
import java.sql.*;
import java.util.ArrayList;

public class VentaDAO {
    Conexion conexion = new Conexion();

    public String insertVenta(String idpel, String tipo, String cantidad,
                               String total, String fecha) {
        try {
            Connection cn = conexion.getConexion();

            // Verificar stock disponible
            PreparedStatement ps = cn.prepareStatement(
                "SELECT stock FROM pelicula WHERE idpelicula=?");
            ps.setInt(1, Integer.parseInt(idpel));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int stockActual = rs.getInt(1);
                int cantidadSolicitada = Integer.parseInt(cantidad);
                if (stockActual < cantidadSolicitada) {
                    return "SIN_STOCK:" + stockActual;
                }
            } else {
                return null;
            }

            // Insertar venta
            CallableStatement cs = cn.prepareCall("{call sp_insertVenta(?,?,?,?,?)}");
            cs.setInt(1, Integer.parseInt(idpel));
            cs.setString(2, tipo);
            cs.setInt(3, Integer.parseInt(cantidad));
            cs.setDouble(4, Double.parseDouble(total));
            cs.setString(5, fecha);
            cs.executeUpdate();

            // Actualizar stock
            CallableStatement csStock = cn.prepareCall("{call sp_actualizarStock(?,?)}");
            csStock.setInt(1, Integer.parseInt(idpel));
            csStock.setInt(2, Integer.parseInt(cantidad));
            csStock.executeUpdate();

            return tipo.equals("venta") ?
                "Venta registrada correctamente." : "Renta registrada correctamente.";
        } catch (Exception e) {
            System.out.println("Error venta: " + e);
            return null;
        }
    }

    public ArrayList<Venta> listVenta() {
        ArrayList<Venta> lista = new ArrayList<>();
        try {
            Connection cn = conexion.getConexion();
            ResultSet rs = cn.prepareStatement(
                "SELECT v.*, p.titulo FROM venta v " +
                "JOIN pelicula p ON v.idpelicula = p.idpelicula " +
                "ORDER BY v.idventa DESC").executeQuery();
            while (rs.next()) {
                Venta v = new Venta();
                v.setIdventa(rs.getString(1));
                v.setIdpelicula(rs.getString(2));
                v.setTipo(rs.getString(3));
                v.setCantidad(rs.getString(4));
                v.setTotal(rs.getString(5));
                v.setFecha(rs.getString(6));
                lista.add(v);
            }
        } catch (Exception e) {}
        return lista;
    }
}