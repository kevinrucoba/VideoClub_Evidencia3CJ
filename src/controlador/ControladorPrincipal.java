package controlador;

import modelo.*;
import vista.JFLogin;
import vista.JFPrincipal;
import java.awt.Image;
import java.awt.Font;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class ControladorPrincipal implements ActionListener {

    JFPrincipal vista;
    PeliculaDAO    modeloPel = new PeliculaDAO();
    VentaDAO       modeloVen = new VentaDAO();
    DevolucionDAO  modeloDev = new DevolucionDAO();

    public ControladorPrincipal(JFPrincipal vista) {
        this.vista = vista;

        // Películas
        vista.btnRegistrarPelicula.addActionListener(this);
        vista.btnEditarPelicula.addActionListener(this);
        vista.btnEliminarPelicula.addActionListener(this);
        vista.btnLimpiarPelicula.addActionListener(this);
        vista.btnSeleccionarImagen.addActionListener(this);
        vista.btnBuscarPelicula.addActionListener(this);
        vista.btnListarPelicula.addActionListener(this);

        // Ventas
        vista.btnRegistrarVenta.addActionListener(this);
        vista.btnListarVenta.addActionListener(this);

        // Devoluciones
        vista.btnRegistrarDevolucion.addActionListener(this);
        vista.btnListarDevoluciones.addActionListener(this);

        // Logout
        vista.btnLogout.addActionListener(this);

        // Cargar galería al iniciar
        cargarPeliculas(modeloPel.listPelicula());
    }

    // ── Mostrar imagen en portada ──
    private void mostrarImagen(String ruta) {
        if (ruta != null && !ruta.isEmpty()) {
            try {
                ImageIcon icon = new ImageIcon(ruta);
                Image img = icon.getImage().getScaledInstance(310, 220, Image.SCALE_SMOOTH);
                vista.lblPortada.setIcon(new ImageIcon(img));
                vista.lblPortada.setText("");
            } catch (Exception e) {
                vista.lblPortada.setIcon(null);
                vista.lblPortada.setText("Sin imagen");
            }
        } else {
            vista.lblPortada.setIcon(null);
            vista.lblPortada.setText("Sin imagen");
        }
    }

    // ── Galería tipo Netflix ──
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
            imgLabel.setBorder(BorderFactory.createLineBorder(new Color(60, 80, 140), 1));

            if (p.getImagen() != null && !p.getImagen().isEmpty()) {
                try {
                    ImageIcon icon = new ImageIcon(p.getImagen());
                    Image img = icon.getImage().getScaledInstance(174, 230, Image.SCALE_SMOOTH);
                    imgLabel.setIcon(new ImageIcon(img));
                    imgLabel.setText("");
                } catch (Exception ex) {
                    imgLabel.setText("Sin imagen");
                }
            }

            // Info debajo de la imagen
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
                "V: $" + p.getPrecioVenta() + "  |  R: $" + p.getPrecioRenta(),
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

            // Clic → llena formulario izquierdo
            tarjeta.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    vista.txtIdPelicula.setText(p.getIdpelicula());
                    vista.txtTitulo.setText(p.getTitulo());
                    vista.txtGenero.setText(p.getGenero());
                    vista.txtAnio.setText(p.getAnio());
                    vista.txtPrecioVenta.setText(p.getPrecioVenta());
                    vista.txtPrecioRenta.setText(p.getPrecioRenta());
                    vista.txtStock.setText(p.getStock());
                    vista.rutaImagenSeleccionada = p.getImagen() != null ? p.getImagen() : "";
                    mostrarImagen(vista.rutaImagenSeleccionada);
                }
                public void mouseEntered(MouseEvent e) {
                    tarjeta.setBackground(new Color(40, 60, 120));
                    tarjeta.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(220, 50, 65), 2),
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

    // ── Cargar galería ──
    private void cargarPeliculas(ArrayList<Pelicula> lista) {
        mostrarGaleria(lista);
    }

    // ── Cargar tabla ventas ──
    private void cargarVentas() {
        DefaultTableModel m = new DefaultTableModel();
        vista.jtVentas.setModel(m);
        m.addColumn("ID");       m.addColumn("ID PEL."); m.addColumn("TIPO");
        m.addColumn("CANTIDAD"); m.addColumn("TOTAL");   m.addColumn("FECHA");
        for (Venta v : modeloVen.listVenta())
            m.addRow(new Object[]{
                v.getIdventa(),   v.getIdpelicula(), v.getTipo(),
                v.getCantidad(),  v.getTotal(),      v.getFecha()
            });
    }

    // ── Cargar tabla devoluciones ──
    private void cargarDevoluciones() {
        DefaultTableModel m = new DefaultTableModel();
        vista.jtDevoluciones.setModel(m);
        m.addColumn("ID DEV."); m.addColumn("ID VENTA");
        m.addColumn("MOTIVO");  m.addColumn("FECHA");
        for (Devolucion d : modeloDev.listDevoluciones())
            m.addRow(new Object[]{
                d.getIddevolucion(), d.getIdventa(),
                d.getMotivo(),       d.getFecha()
            });
    }

    // ── Limpiar formulario películas ──
    private void limpiar() {
        vista.txtIdPelicula.setText("");    vista.txtTitulo.setText("");
        vista.txtGenero.setText("");        vista.txtAnio.setText("");
        vista.txtPrecioVenta.setText("");   vista.txtPrecioRenta.setText("");
        vista.txtStock.setText("");         vista.txtBuscar.setText("");
        vista.rutaImagenSeleccionada = "";
        mostrarImagen("");
    }

    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        // ════════════════════════════════
        // PELÍCULAS
        // ════════════════════════════════

        // ── Seleccionar imagen ──
        if (src == vista.btnSeleccionarImagen) {
            JFileChooser fc = new JFileChooser();
            fc.setDialogTitle("Seleccionar portada");
            fc.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                "Imágenes (jpg, png, jpeg)", "jpg", "png", "jpeg"));
            if (fc.showOpenDialog(vista) == JFileChooser.APPROVE_OPTION) {
                vista.rutaImagenSeleccionada = fc.getSelectedFile().getAbsolutePath();
                mostrarImagen(vista.rutaImagenSeleccionada);
            }
        }

        // ── Registrar película ──
        if (src == vista.btnRegistrarPelicula) {
            if (vista.txtTitulo.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista,
                    "El título es obligatorio.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            String r = modeloPel.insertPelicula(
                vista.txtTitulo.getText(),      vista.txtGenero.getText(),
                vista.txtAnio.getText(),         vista.txtPrecioVenta.getText(),
                vista.txtPrecioRenta.getText(),  vista.txtStock.getText(),
                vista.rutaImagenSeleccionada);
            JOptionPane.showMessageDialog(vista,
                r != null ? "✅ " + r : "❌ Error al registrar.",
                r != null ? "Éxito" : "Error",
                r != null ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);
            if (r != null) { cargarPeliculas(modeloPel.listPelicula()); limpiar(); }
        }

        // ── Editar película ──
        if (src == vista.btnEditarPelicula) {
            if (vista.txtIdPelicula.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista,
                    "Primero selecciona una película de la galería.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(vista,
                "¿Deseas editar: \"" + vista.txtTitulo.getText() + "\"?",
                "Confirmar edición", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                int f = modeloPel.editPelicula(
                    vista.txtIdPelicula.getText(),  vista.txtTitulo.getText(),
                    vista.txtGenero.getText(),       vista.txtAnio.getText(),
                    vista.txtPrecioVenta.getText(),  vista.txtPrecioRenta.getText(),
                    vista.txtStock.getText(),        vista.rutaImagenSeleccionada);
                JOptionPane.showMessageDialog(vista,
                    f > 0 ? "✅ Película actualizada." : "❌ Error al actualizar.",
                    f > 0 ? "Éxito" : "Error",
                    f > 0 ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);
                cargarPeliculas(modeloPel.listPelicula());
                limpiar();
            }
        }

        // ── Eliminar película ──
        if (src == vista.btnEliminarPelicula) {
            if (vista.txtIdPelicula.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista,
                    "Primero selecciona una película de la galería.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(vista,
                "¿Eliminar: \"" + vista.txtTitulo.getText() + "\"?\n"
                + "Esta acción no se puede deshacer.",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                int f = modeloPel.deletePelicula(vista.txtIdPelicula.getText());
                JOptionPane.showMessageDialog(vista,
                    f > 0 ? "✅ Película eliminada." : "❌ Error al eliminar.",
                    f > 0 ? "Éxito" : "Error",
                    f > 0 ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);
                cargarPeliculas(modeloPel.listPelicula());
                limpiar();
            }
        }

        // ── Listar películas ──
        if (src == vista.btnListarPelicula)
            cargarPeliculas(modeloPel.listPelicula());

        // ── Buscar película ──
        if (src == vista.btnBuscarPelicula) {
            if (vista.txtBuscar.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista,
                    "Escribe un título para buscar.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            cargarPeliculas(modeloPel.buscaPelicula(vista.txtBuscar.getText()));
        }

        // ── Limpiar ──
        if (src == vista.btnLimpiarPelicula) limpiar();

        // ════════════════════════════════
        // VENTAS
        // ════════════════════════════════

        if (src == vista.btnRegistrarVenta) {
            if (vista.txtIdVenta_Pelicula.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista,
                    "Ingresa el ID de la película.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            String r = modeloVen.insertVenta(
                vista.txtIdVenta_Pelicula.getText(),
                (String) vista.cbTipo.getSelectedItem(),
                vista.txtCantidad.getText(),
                vista.txtTotal.getText(),
                vista.txtFecha.getText());

            if (r != null && r.startsWith("SIN_STOCK:")) {
                String stockActual = r.split(":")[1];
                JOptionPane.showMessageDialog(vista,
                    "❌ Stock insuficiente.\nStock disponible: " + stockActual,
                    "Sin stock", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(vista,
                    r != null ? "✅ " + r : "❌ Error al registrar venta.",
                    r != null ? "Éxito" : "Error",
                    r != null ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);
                if (r != null) {
                    cargarVentas();
                    cargarPeliculas(modeloPel.listPelicula()); // refresca stock en galería
                    vista.txtIdVenta_Pelicula.setText("");
                    vista.txtCantidad.setText("");
                    vista.txtTotal.setText("");
                    vista.txtFecha.setText("");
                }
            }
        }

        if (src == vista.btnListarVenta) cargarVentas();

        // ════════════════════════════════
        // DEVOLUCIONES
        // ════════════════════════════════

        if (src == vista.btnRegistrarDevolucion) {
            if (vista.txtIdVentaDev.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista,
                    "Ingresa el ID de la venta a devolver.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(vista,
                "¿Confirmar devolución de la venta ID: "
                + vista.txtIdVentaDev.getText() + "?\n"
                + "El stock será restaurado automáticamente.",
                "Confirmar devolución", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String r = modeloDev.insertDevolucion(
                    vista.txtIdVentaDev.getText(),
                    vista.txtMotivoDev.getText(),
                    vista.txtFechaDev.getText());
                JOptionPane.showMessageDialog(vista,
                    r != null ? "✅ " + r : "❌ Error al registrar devolución.",
                    r != null ? "Éxito" : "Error",
                    r != null ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);
                if (r != null) {
                    cargarDevoluciones();
                    cargarPeliculas(modeloPel.listPelicula()); // refresca stock
                    vista.txtIdVentaDev.setText("");
                    vista.txtMotivoDev.setText("");
                    vista.txtFechaDev.setText("");
                }
            }
        }

        if (src == vista.btnListarDevoluciones) cargarDevoluciones();

        // ════════════════════════════════
        // CERRAR SESIÓN
        // ════════════════════════════════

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