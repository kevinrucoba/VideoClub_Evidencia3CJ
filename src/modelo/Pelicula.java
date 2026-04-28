/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author vin_r
 */

public class Pelicula {
    private String idpelicula, titulo, genero, anio, precioVenta, precioRenta, stock, imagen;

    public Pelicula() {}

    public String getIdpelicula() { return idpelicula; }
    public void setIdpelicula(String idpelicula) { this.idpelicula = idpelicula; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public String getAnio() { return anio; }
    public void setAnio(String anio) { this.anio = anio; }
    public String getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(String precioVenta) { this.precioVenta = precioVenta; }
    public String getPrecioRenta() { return precioRenta; }
    public void setPrecioRenta(String precioRenta) { this.precioRenta = precioRenta; }
    public String getStock() { return stock; }
    public void setStock(String stock) { this.stock = stock; }
    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }
}
