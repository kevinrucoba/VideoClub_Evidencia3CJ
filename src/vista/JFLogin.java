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

public class JFLogin extends JFrame {

    public JTextField txtUsuario;
    public JPasswordField txtPassword;
    public JButton btnEntrar;
    public JButton btnSalir;

    static final Color C_BG      = new Color(15, 20, 45);
    static final Color C_PANEL   = new Color(25, 35, 70);
    static final Color C_RED     = new Color(220, 50, 65);
    static final Color C_GOLD    = new Color(255, 200, 50);
    static final Color C_LIGHT   = new Color(200, 210, 235);
    static final Color C_FIELD   = new Color(35, 50, 95);

    public JFLogin() {
        initComponents();
        this.setTitle("VideoClub - Iniciar Sesión");
        this.setSize(420, 520);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
    }

    private void initComponents() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(C_BG);

        // ── Header ──
        JPanel header = new JPanel(new GridLayout(3, 1, 0, 6));
        header.setBackground(C_BG);
        header.setBorder(BorderFactory.createEmptyBorder(45, 30, 25, 30));

        JLabel lblIcon = new JLabel("🎬", SwingConstants.CENTER);
        lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 55));

        JLabel lblTitle = new JLabel("VideoClub", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblTitle.setForeground(C_GOLD);

        JLabel lblSub = new JLabel("Sistema de Ventas y Rentas", SwingConstants.CENTER);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(C_LIGHT);

        header.add(lblIcon);
        header.add(lblTitle);
        header.add(lblSub);

        // ── Formulario ──
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(C_PANEL);
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_RED, 1),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));

        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridwidth = 1;

        JLabel lUser = new JLabel("Usuario");
        lUser.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lUser.setForeground(C_LIGHT);
        g.gridx = 0; g.gridy = 0; g.insets = new Insets(0, 0, 4, 0);
        form.add(lUser, g);

        txtUsuario = new JTextField();
        txtUsuario.setPreferredSize(new Dimension(290, 42));
        txtUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsuario.setBackground(C_FIELD);
        txtUsuario.setForeground(Color.WHITE);
        txtUsuario.setCaretColor(Color.WHITE);
        txtUsuario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_RED, 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        g.gridy = 1; g.insets = new Insets(0, 0, 18, 0);
        form.add(txtUsuario, g);

        JLabel lPass = new JLabel("Contraseña");
        lPass.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lPass.setForeground(C_LIGHT);
        g.gridy = 2; g.insets = new Insets(0, 0, 4, 0);
        form.add(lPass, g);

        txtPassword = new JPasswordField();
        txtPassword.setPreferredSize(new Dimension(290, 42));
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPassword.setBackground(C_FIELD);
        txtPassword.setForeground(Color.WHITE);
        txtPassword.setCaretColor(Color.WHITE);
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_RED, 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        g.gridy = 3; g.insets = new Insets(0, 0, 25, 0);
        form.add(txtPassword, g);

        // Botones
        JPanel btns = new JPanel(new GridLayout(1, 2, 15, 0));
        btns.setBackground(C_PANEL);

        btnEntrar = new JButton("Entrar");
        btnEntrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnEntrar.setBackground(C_RED);
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFocusPainted(false);
        btnEntrar.setBorderPainted(false);
        btnEntrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEntrar.setPreferredSize(new Dimension(120, 42));

        btnSalir = new JButton("Salir");
        btnSalir.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSalir.setBackground(new Color(55, 65, 100));
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setFocusPainted(false);
        btnSalir.setBorderPainted(false);
        btnSalir.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btns.add(btnEntrar);
        btns.add(btnSalir);
        g.gridy = 4; g.insets = new Insets(0, 0, 0, 0);
        form.add(btns, g);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(C_BG);
        center.setBorder(BorderFactory.createEmptyBorder(0, 30, 35, 30));
        center.add(form);

        main.add(header, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);
        this.add(main);
    }
}
