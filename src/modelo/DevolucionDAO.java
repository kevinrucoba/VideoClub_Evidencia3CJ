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

public class DevolucionDAO {
    Conexion conexion = new Conexion();

    public String insertDevolucion(String idventa, String motivo, String fecha) {
        try {
            Connection cn = conexion.getConexion();
            CallableStatement cs = cn.prepareCall("{call sp_insertDevolucion(?,?,?)}");
            cs.setInt(1, Integer.parseInt(idventa));
            cs.setString(2, motivo);
            cs.setString(3, fecha);
            cs.executeUpdate();
            return "Devolución registrada. Stock restaurado.";
        } catch (Exception e) {
            System.out.println("Error devolucion: " + e);
            return null;
        }
    }

    public ArrayList<Devolucion> listDevoluciones() {
        ArrayList<Devolucion> lista = new ArrayList<>();
        try {
            Connection cn = conexion.getConexion();
            ResultSet rs = cn.prepareStatement("SELECT * FROM devolucion").executeQuery();
            while (rs.next()) {
                Devolucion d = new Devolucion();
                d.setIddevolucion(rs.getString(1));
                d.setIdventa(rs.getString(2));
                d.setMotivo(rs.getString(3));
                d.setFecha(rs.getString(4));
                lista.add(d);
            }
        } catch (Exception e) {}
        return lista;
    }
}
