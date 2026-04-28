/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author vin_r
 */

import javax.swing.*;
import java.awt.*;

public class JFCliente extends JFrame {

    static final Color C_DARK   = new Color(15, 20, 45);
    static final Color C_HEADER = new Color(20, 30, 60);
    static final Color C_RED    = new Color(220, 50, 65);
    static final Color C_PURPLE = new Color(130, 50, 180);
    static final Color C_GREEN  = new Color(40, 170, 90);
    static final Color C_WHITE  = Color.WHITE;

    public JLabel lblBienvenido;
    public JButton btnLogout;
    public JTextField txtBuscar;
    public JButton btnBuscar, btnListar;
    public JPanel panelGaleria;

    public JFCliente() {
        initComponents();
        this.setTitle("🎬 VideoClub - Catálogo de Películas");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void initComponents() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(C_DARK);

        // ── Header ──
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(C_HEADER);
        header.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        left.setBackground(C_HEADER);

        JLabel ico = new JLabel("🎬");
        ico.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));

        JLabel tit = new JLabel("VideoClub");
        tit.setFont(new Font("Segoe UI", Font.BOLD, 22));
        tit.setForeground(new Color(255, 200, 50));

        lblBienvenido = new JLabel("Bienvenido");
        lblBienvenido.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblBienvenido.setForeground(new Color(180, 200, 230));

        left.add(ico); left.add(tit);
        left.add(Box.createHorizontalStrut(20));
        left.add(lblBienvenido);

        btnLogout = new JButton("Cerrar Sesión");
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnLogout.setBackground(C_RED); btnLogout.setForeground(C_WHITE);
        btnLogout.setFocusPainted(false); btnLogout.setBorderPainted(false);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        right.setBackground(C_HEADER);
        right.add(btnLogout);

        header.add(left,  BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);

        // ── Barra búsqueda ──
        JPanel buscarBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        buscarBar.setBackground(new Color(25, 35, 70));
        buscarBar.setBorder(BorderFactory.createEmptyBorder(4, 15, 4, 15));

        JLabel lblCat = new JLabel("🎬  Catálogo de Películas");
        lblCat.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblCat.setForeground(new Color(255, 200, 50));

        JLabel lblFiltro = new JLabel("🔍  Buscar:");
        lblFiltro.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblFiltro.setForeground(new Color(200, 210, 235));

        txtBuscar = new JTextField();
        txtBuscar.setPreferredSize(new Dimension(280, 34));
        txtBuscar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtBuscar.setBackground(new Color(35, 50, 95));
        txtBuscar.setForeground(C_WHITE);
        txtBuscar.setCaretColor(C_WHITE);
        txtBuscar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 100, 160), 1),
            BorderFactory.createEmptyBorder(4, 10, 4, 10)));

        btnBuscar = new JButton("🔍  Buscar");
        btnBuscar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnBuscar.setBackground(C_PURPLE); btnBuscar.setForeground(C_WHITE);
        btnBuscar.setFocusPainted(false); btnBuscar.setBorderPainted(false);
        btnBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBuscar.setPreferredSize(new Dimension(120, 34));

        btnListar = new JButton("☰  Ver Todo");
        btnListar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnListar.setBackground(C_GREEN); btnListar.setForeground(C_WHITE);
        btnListar.setFocusPainted(false); btnListar.setBorderPainted(false);
        btnListar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnListar.setPreferredSize(new Dimension(120, 34));

        buscarBar.add(lblCat);
        buscarBar.add(Box.createHorizontalStrut(30));
        buscarBar.add(lblFiltro);
        buscarBar.add(txtBuscar);
        buscarBar.add(btnBuscar);
        buscarBar.add(btnListar);

        // ── Galería ──
        panelGaleria = new JPanel(new JFPrincipal.WrapLayout(FlowLayout.LEFT, 14, 14));
        panelGaleria.setBackground(C_DARK);

        JScrollPane scroll = new JScrollPane(panelGaleria);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(C_DARK);
        scroll.getVerticalScrollBar().setUnitIncrement(20);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(C_DARK);
        centro.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        centro.add(scroll);

        main.add(header,    BorderLayout.NORTH);
        main.add(buscarBar, BorderLayout.CENTER);
        main.add(centro,    BorderLayout.SOUTH);

        // Usar BorderLayout correctamente
        JPanel content = new JPanel(new BorderLayout());
        content.add(buscarBar, BorderLayout.NORTH);
        content.add(scroll,    BorderLayout.CENTER);
        content.setBackground(C_DARK);

        main.add(header,  BorderLayout.NORTH);
        main.add(content, BorderLayout.CENTER);
        this.add(main);
    }
}
