/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author vin_r
 */

import modelo.Conexion;
import vista.JFLogin;
import vista.JFPrincipal;
import vista.JFCliente;
import java.awt.event.*;
import java.sql.*;
import javax.swing.JOptionPane;

public class ControladorLogin implements ActionListener {
    JFLogin vista;

    public ControladorLogin(JFLogin vista) {
        this.vista = vista;
        this.vista.btnEntrar.addActionListener(this);
        this.vista.btnSalir.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnEntrar) {
            String usuario  = vista.txtUsuario.getText();
            String password = new String(vista.txtPassword.getPassword());

            if (usuario.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(vista,
                    "Ingrese usuario y contraseña.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            String tipo = validar(usuario, password);

            if (tipo != null) {
                vista.setVisible(false);
                if (tipo.equals("Administrador")) {
                    // ── Admin: acceso completo ──
                    JFPrincipal principal = new JFPrincipal();
                    principal.lblBienvenido.setText(
                        "Bienvenido, " + usuario + "  |  " + tipo);
                    new ControladorPrincipal(principal);
                    principal.setVisible(true);
                } else {
                    // ── Cliente: solo ver catálogo ──
                    JFCliente cliente = new JFCliente();
                    cliente.lblBienvenido.setText(
                        "Bienvenido, " + usuario + "  |  " + tipo);
                    new ControladorCliente(cliente);
                    cliente.setVisible(true);
                }
            } else {
                JOptionPane.showMessageDialog(vista,
                    "Usuario o contraseña incorrectos.", "Error",
                    JOptionPane.ERROR_MESSAGE);
                vista.txtPassword.setText("");
            }
        }
        if (e.getSource() == vista.btnSalir) System.exit(0);
    }

    private String validar(String usuario, String password) {
        try {
            Connection cn = new Conexion().getConexion();
            PreparedStatement ps = cn.prepareStatement(
                "SELECT tipousuario FROM usuario WHERE usuario=? AND password=?");
            ps.setString(1, usuario);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getString("tipousuario");
        } catch (Exception e) {
            System.out.println("Error login: " + e);
        }
        return null;
    }
}