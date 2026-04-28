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

public class PeliculaDAO {
    Conexion conexion = new Conexion();

    public String insertPelicula(String titulo, String genero, String anio,
                              String venta, String renta, String stock, String imagen) {
    try {
        Connection cn = conexion.getConexion();
        CallableStatement cs = cn.prepareCall("{call sp_insertPelicula(?,?,?,?,?,?,?)}");
        cs.setString(1, titulo);
        cs.setString(2, genero);
        cs.setString(3, anio);
        cs.setDouble(4, Double.parseDouble(venta));
        cs.setDouble(5, Double.parseDouble(renta));
        cs.setInt(6, Integer.parseInt(stock));
        cs.setString(7, imagen);
        return cs.executeUpdate() > 0 ? "Película registrada correctamente." : null;
    } catch (Exception e) { return null; }
}

public int editPelicula(String id, String titulo, String genero, String anio,
                         String venta, String renta, String stock, String imagen) {
    try {
        Connection cn = conexion.getConexion();
        CallableStatement cs = cn.prepareCall("{call sp_editPelicula(?,?,?,?,?,?,?,?)}");
        cs.setInt(1, Integer.parseInt(id));
        cs.setString(2, titulo);
        cs.setString(3, genero);
        cs.setString(4, anio);
        cs.setDouble(5, Double.parseDouble(venta));
        cs.setDouble(6, Double.parseDouble(renta));
        cs.setInt(7, Integer.parseInt(stock));
        cs.setString(8, imagen);
        return cs.executeUpdate();
    } catch (Exception e) { return 0; }
}

    public ArrayList<Pelicula> listPelicula() {
        ArrayList<Pelicula> lista = new ArrayList<>();
        try {
            Connection cn = conexion.getConexion();
            ResultSet rs = cn.prepareStatement("SELECT * FROM pelicula").executeQuery();
            while (rs.next()) {
                Pelicula p = new Pelicula();
                p.setIdpelicula(rs.getString(1)); p.setTitulo(rs.getString(2));
                p.setGenero(rs.getString(3));     p.setAnio(rs.getString(4));
                p.setPrecioVenta(rs.getString(5)); p.setPrecioRenta(rs.getString(6));
                p.setStock(rs.getString(7));
                p.setImagen(rs.getString(8));
                lista.add(p);
            }
        } catch (Exception e) {}
        return lista;
    }

    public int deletePelicula(String id) {
        try {
            Connection cn = conexion.getConexion();
            CallableStatement cs = cn.prepareCall("{call sp_deletePelicula(?)}");
            cs.setInt(1, Integer.parseInt(id));
            return cs.executeUpdate();
        } catch (Exception e) { return 0; }
    }

    public ArrayList<Pelicula> buscaPelicula(String titulo) {
        ArrayList<Pelicula> lista = new ArrayList<>();
        try {
            Connection cn = conexion.getConexion();
            CallableStatement cs = cn.prepareCall("{call sp_buscaPelicula(?)}");
            cs.setString(1, titulo);
            ResultSet rs = cs.executeQuery();
            while (rs.next()) {
                Pelicula p = new Pelicula();
                p.setIdpelicula(rs.getString(1)); p.setTitulo(rs.getString(2));
                p.setGenero(rs.getString(3));     p.setAnio(rs.getString(4));
                p.setPrecioVenta(rs.getString(5)); p.setPrecioRenta(rs.getString(6));
                p.setStock(rs.getString(7));
                p.setImagen(rs.getString(8));
                lista.add(p);
            }
        } catch (Exception e) {}
        return lista;
    }
}
