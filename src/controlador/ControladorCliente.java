/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author vin_r
 */

import modelo.Pelicula;
import modelo.PeliculaDAO;
import vista.JFCliente;
import vista.JFLogin;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class ControladorCliente implements ActionListener {
    JFCliente vista;
    PeliculaDAO modeloPel = new PeliculaDAO();

    public ControladorCliente(JFCliente vista) {
        this.vista = vista;
        vista.btnBuscar.addActionListener(this);
        vista.btnListar.addActionListener(this);
        vista.btnLogout.addActionListener(this);

        // Cargar galería al iniciar
        mostrarGaleria(modeloPel.listPelicula());
    }

    private void mostrarGaleria(ArrayList<Pelicula> lista) {
        vista.panelGaleria.removeAll();

        for (Pelicula p : lista) {
            JPanel tarjeta = new JPanel(new BorderLayout(0, 5));
            tarjeta.setBackground(new Color(25, 35, 70));
            tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 80, 140), 1),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));
            tarjeta.setPreferredSize(new Dimension(190, 340));
            tarjeta.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // Imagen
            JLabel imgLabel = new JLabel("Sin imagen", SwingConstants.CENTER);
            imgLabel.setPreferredSize(new Dimension(174, 230));
            imgLabel.setOpaque(true);
            imgLabel.setBackground(new Color(15, 20, 45));
            imgLabel.setForeground(new Color(130, 140, 160));
            imgLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
            imgLabel.setBorder(BorderFactory.createLineBorder(new Color(60, 80, 140)));

            if (p.getImagen() != null && !p.getImagen().isEmpty()) {
                try {
                    ImageIcon icon = new ImageIcon(p.getImagen());
                    Image img = icon.getImage().getScaledInstance(174, 230, Image.SCALE_SMOOTH);
                    imgLabel.setIcon(new ImageIcon(img));
                    imgLabel.setText("");
                } catch (Exception ex) {}
            }

            // Info
            JPanel info = new JPanel(new GridLayout(4, 1, 0, 2));
            info.setBackground(new Color(25, 35, 70));

            JLabel lblTit = new JLabel(p.getTitulo(), SwingConstants.CENTER);
            lblTit.setFont(new Font("Segoe UI", Font.BOLD, 12));
            lblTit.setForeground(new Color(255, 200, 50));

            JLabel lblGen = new JLabel(p.getGenero() + "  •  " + p.getAnio(),
                SwingConstants.CENTER);
            lblGen.setFont(new Font("Segoe UI", Font.PLAIN, 10));
            lblGen.setForeground(new Color(180, 190, 220));

            JLabel lblPrecios = new JLabel(
                "Venta: $" + p.getPrecioVenta() + "  |  Renta: $" + p.getPrecioRenta(),
                SwingConstants.CENTER);
            lblPrecios.setFont(new Font("Segoe UI", Font.BOLD, 10));
            lblPrecios.setForeground(new Color(100, 200, 120));

            // Stock con color según disponibilidad
            int stock = 0;
            try { stock = Integer.parseInt(p.getStock()); } catch (Exception ex) {}
            JLabel lblStock = new JLabel(
                stock > 0 ? "✅ Stock: " + stock : "❌ No disponible",
                SwingConstants.CENTER);
            lblStock.setFont(new Font("Segoe UI", Font.BOLD, 10));
            lblStock.setForeground(stock > 0
                ? new Color(100, 200, 120) : new Color(220, 80, 80));

            info.add(lblTit);
            info.add(lblGen);
            info.add(lblPrecios);
            info.add(lblStock);

            tarjeta.add(imgLabel, BorderLayout.CENTER);
            tarjeta.add(info,     BorderLayout.SOUTH);

            // Hover
            tarjeta.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    tarjeta.setBackground(new Color(40, 60, 120));
                    tarjeta.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(255, 200, 50), 2),
                        BorderFactory.createEmptyBorder(7, 7, 7, 7)));
                }
                public void mouseExited(MouseEvent e) {
                    tarjeta.setBackground(new Color(25, 35, 70));
                    tarjeta.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(60, 80, 140), 1),
                        BorderFactory.createEmptyBorder(8, 8, 8, 8)));
                }
            });

            vista.panelGaleria.add(tarjeta);
        }

        vista.panelGaleria.revalidate();
        vista.panelGaleria.repaint();
    }

    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == vista.btnBuscar) {
            if (vista.txtBuscar.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista,
                    "Escribe un título para buscar.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            mostrarGaleria(modeloPel.buscaPelicula(vista.txtBuscar.getText()));
        }

        if (src == vista.btnListar)
            mostrarGaleria(modeloPel.listPelicula());

        if (src == vista.btnLogout) {
            int ok = JOptionPane.showConfirmDialog(vista,
                "¿Deseas cerrar sesión?", "Confirmar",
                JOptionPane.YES_NO_OPTION);
            if (ok == JOptionPane.YES_OPTION) {
                vista.setVisible(false);
                JFLogin login = new JFLogin();
                new ControladorLogin(login);
                login.setVisible(true);
            }
        }
    }
}