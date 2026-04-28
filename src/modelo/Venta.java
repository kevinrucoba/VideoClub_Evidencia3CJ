/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author vin_r
 */

public class Venta {
    private String idventa, idpelicula, tipo, cantidad, total, fecha;

    public Venta() {}

    public String getIdventa() { return idventa; }
    public void setIdventa(String idventa) { this.idventa = idventa; }
    public String getIdpelicula() { return idpelicula; }
    public void setIdpelicula(String idpelicula) { this.idpelicula = idpelicula; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getCantidad() { return cantidad; }
    public void setCantidad(String cantidad) { this.cantidad = cantidad; }
    public String getTotal() { return total; }
    public void setTotal(String total) { this.total = total; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
}
