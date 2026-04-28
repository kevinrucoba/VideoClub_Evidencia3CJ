package vista;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class JFPrincipal extends JFrame {

    static final Color C_BG       = new Color(240, 242, 250);
    static final Color C_HEADER   = new Color(20, 30, 60);
    static final Color C_DARK     = new Color(15, 20, 45);
    static final Color C_RED      = new Color(220, 50, 65);
    static final Color C_BLUE     = new Color(50, 100, 200);
    static final Color C_GREEN    = new Color(40, 170, 90);
    static final Color C_ORANGE   = new Color(230, 140, 30);
    static final Color C_PURPLE   = new Color(130, 50, 180);
    static final Color C_GRAY     = new Color(100, 110, 130);
    static final Color C_WHITE    = Color.WHITE;

    // Header
    public JLabel lblBienvenido;
    public JButton btnLogout;

    // Película - Formulario
    public JTextField txtIdPelicula, txtTitulo, txtGenero;
    public JTextField txtAnio, txtPrecioVenta, txtPrecioRenta, txtStock;
    public JButton btnRegistrarPelicula, btnEditarPelicula;
    public JButton btnEliminarPelicula, btnLimpiarPelicula;
    public JLabel lblPortada;
    public JButton btnSeleccionarImagen;
    public String rutaImagenSeleccionada = "";

    // Película - Galería y búsqueda
    public JTextField txtBuscar;
    public JButton btnBuscarPelicula, btnListarPelicula;
    public JPanel panelGaleria;

    // Venta
    public JTextField txtIdVenta_Pelicula, txtCantidad, txtTotal, txtFecha;
    public JComboBox<String> cbTipo;
    public JButton btnRegistrarVenta, btnListarVenta;
    public JTable jtVentas;
    
    // Devoluciones
public JTextField txtIdVentaDev, txtMotivoDev, txtFechaDev;
public JButton btnRegistrarDevolucion, btnListarDevoluciones;
public JTable jtDevoluciones;

    public JFPrincipal() {
        initComponents();
        this.setTitle("🎬 VideoClub - Sistema de Gestión");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    // ── Helpers ──
    private JButton boton(String txt, Color c) {
        JButton b = new JButton(txt);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setBackground(c); b.setForeground(C_WHITE);
        b.setFocusPainted(false); b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(150, 36));
        return b;
    }

    private JTextField campo() {
        JTextField t = new JTextField();
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 190, 210), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        return t;
    }

    private JLabel label(String txt) {
        JLabel l = new JLabel(txt);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setForeground(new Color(40, 55, 90));
        return l;
    }

    private void estilizarTabla(JTable t) {
        t.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        t.setRowHeight(28);
        t.setGridColor(new Color(220, 225, 235));
        t.setSelectionBackground(new Color(50, 100, 200, 70));
        t.setSelectionForeground(Color.BLACK);
        JTableHeader h = t.getTableHeader();
        h.setFont(new Font("Segoe UI", Font.BOLD, 12));
        h.setBackground(C_HEADER); h.setForeground(C_WHITE);
        h.setPreferredSize(new Dimension(0, 35));
        t.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean sel, boolean focus, int row, int col) {
                Component c = super.getTableCellRendererComponent(
                    table, value, sel, focus, row, col);
                if (!sel) c.setBackground(row % 2 == 0 ? C_WHITE : new Color(235, 240, 255));
                return c;
            }
        });
    }

    // ══════════════════════════════════════════
    // PANEL IZQUIERDO — Formulario de película
    // ══════════════════════════════════════════
    private JPanel panelIzquierdo() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(C_WHITE);
        panel.setPreferredSize(new Dimension(360, 0));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(210, 215, 230)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        // ── Título del panel ──
        JLabel lblTitPanel = new JLabel("📋  Datos de Película");
        lblTitPanel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblTitPanel.setForeground(C_HEADER);
        lblTitPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, C_BLUE),
            BorderFactory.createEmptyBorder(0, 0, 10, 0)));

        // ── Imagen portada ──
        JPanel imagenPanel = new JPanel(new BorderLayout(0, 6));
        imagenPanel.setBackground(C_WHITE);

        lblPortada = new JLabel("Sin imagen", SwingConstants.CENTER);
        lblPortada.setPreferredSize(new Dimension(50, 100));
        lblPortada.setOpaque(true);
        lblPortada.setBackground(new Color(230, 235, 245));
        lblPortada.setForeground(new Color(130, 140, 160));
        lblPortada.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblPortada.setBorder(BorderFactory.createLineBorder(new Color(180, 190, 210), 1));

        btnSeleccionarImagen = new JButton("🖼  Seleccionar Portada");
        btnSeleccionarImagen.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSeleccionarImagen.setBackground(new Color(70, 130, 180));
        btnSeleccionarImagen.setForeground(C_WHITE);
        btnSeleccionarImagen.setFocusPainted(false);
        btnSeleccionarImagen.setBorderPainted(false);
        btnSeleccionarImagen.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSeleccionarImagen.setPreferredSize(new Dimension(310, 34));

        imagenPanel.add(lblPortada,           BorderLayout.CENTER);
        imagenPanel.add(btnSeleccionarImagen, BorderLayout.SOUTH);

        // ── Campos del formulario ──
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(C_WHITE);

        txtIdPelicula  = campo(); txtTitulo      = campo();
        txtGenero      = campo(); txtAnio        = campo();
        txtPrecioVenta = campo(); txtPrecioRenta = campo();
        txtStock       = campo();

        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5, 0, 5, 8);

        // ID
        g.gridx=0; g.gridy=0; g.weightx=0.35; form.add(label("ID Película:"), g);
        g.gridx=1; g.weightx=0.65;             form.add(txtIdPelicula, g);
        // Título
        g.gridx=0; g.gridy=1; g.weightx=0.35; form.add(label("Título:"), g);
        g.gridx=1; g.weightx=0.65;             form.add(txtTitulo, g);
        // Género
        g.gridx=0; g.gridy=2; g.weightx=0.35; form.add(label("Género:"), g);
        g.gridx=1; g.weightx=0.65;             form.add(txtGenero, g);
        // Año
        g.gridx=0; g.gridy=3; g.weightx=0.35; form.add(label("Año:"), g);
        g.gridx=1; g.weightx=0.65;             form.add(txtAnio, g);
        // Precio Venta
        g.gridx=0; g.gridy=4; g.weightx=0.35; form.add(label("Precio Venta:"), g);
        g.gridx=1; g.weightx=0.65;             form.add(txtPrecioVenta, g);
        // Precio Renta
        g.gridx=0; g.gridy=5; g.weightx=0.35; form.add(label("Precio Renta:"), g);
        g.gridx=1; g.weightx=0.65;             form.add(txtPrecioRenta, g);
        // Stock
        g.gridx=0; g.gridy=6; g.weightx=0.35; form.add(label("Stock:"), g);
        g.gridx=1; g.weightx=0.65;             form.add(txtStock, g);

        // ── Botones CRUD ──
        btnRegistrarPelicula = boton("✚  Registrar",  C_BLUE);
        btnEditarPelicula    = boton("✎  Editar",      C_ORANGE);
        btnEliminarPelicula  = boton("✖  Eliminar",    C_RED);
        btnLimpiarPelicula   = boton("↺  Limpiar",     C_GRAY);

        btnRegistrarPelicula.setPreferredSize(new Dimension(145, 36));
        btnEditarPelicula.setPreferredSize(new Dimension(145, 36));
        btnEliminarPelicula.setPreferredSize(new Dimension(145, 36));
        btnLimpiarPelicula.setPreferredSize(new Dimension(145, 36));

        JPanel btns = new JPanel(new GridLayout(2, 2, 8, 8));
        btns.setBackground(C_WHITE);
        btns.add(btnRegistrarPelicula);
        btns.add(btnEditarPelicula);
        btns.add(btnEliminarPelicula);
        btns.add(btnLimpiarPelicula);

        // ── Contenido central ──
        JPanel centro = new JPanel(new BorderLayout(0, 12));
        centro.setBackground(C_WHITE);
        centro.add(imagenPanel, BorderLayout.NORTH);
        centro.add(form,        BorderLayout.CENTER);
        centro.add(btns,        BorderLayout.SOUTH);

        panel.add(lblTitPanel, BorderLayout.NORTH);
        panel.add(centro,      BorderLayout.CENTER);
        return panel;
    }

    // ══════════════════════════════════════════
    // PANEL DERECHO — Búsqueda + Galería
    // ══════════════════════════════════════════
    private JPanel panelDerecho() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(C_DARK);
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // ── Barra de búsqueda ──
        JPanel buscarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        buscarPanel.setBackground(new Color(25, 35, 70));
        buscarPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(60, 80, 140), 1),
            BorderFactory.createEmptyBorder(4, 10, 4, 10)));

        JLabel lblFiltro = new JLabel("🔍  Buscar:");
        lblFiltro.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblFiltro.setForeground(new Color(200, 210, 235));

        txtBuscar = new JTextField();
        txtBuscar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtBuscar.setBackground(new Color(35, 50, 95));
        txtBuscar.setForeground(Color.WHITE);
        txtBuscar.setCaretColor(Color.WHITE);
        txtBuscar.setPreferredSize(new Dimension(280, 34));
        txtBuscar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 100, 160), 1),
            BorderFactory.createEmptyBorder(4, 10, 4, 10)));

        btnBuscarPelicula = new JButton("🔍  Buscar");
        btnBuscarPelicula.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnBuscarPelicula.setBackground(C_PURPLE);
        btnBuscarPelicula.setForeground(C_WHITE);
        btnBuscarPelicula.setFocusPainted(false);
        btnBuscarPelicula.setBorderPainted(false);
        btnBuscarPelicula.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBuscarPelicula.setPreferredSize(new Dimension(120, 34));

        btnListarPelicula = new JButton("☰  Listar Todo");
        btnListarPelicula.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnListarPelicula.setBackground(C_GREEN);
        btnListarPelicula.setForeground(C_WHITE);
        btnListarPelicula.setFocusPainted(false);
        btnListarPelicula.setBorderPainted(false);
        btnListarPelicula.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnListarPelicula.setPreferredSize(new Dimension(130, 34));

        JLabel lblTotalPel = new JLabel("Catálogo de Películas");
        lblTotalPel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTotalPel.setForeground(new Color(255, 200, 50));

        buscarPanel.add(lblTotalPel);
        buscarPanel.add(Box.createHorizontalStrut(20));
        buscarPanel.add(lblFiltro);
        buscarPanel.add(txtBuscar);
        buscarPanel.add(btnBuscarPelicula);
        buscarPanel.add(btnListarPelicula);

        // ── Galería tipo Netflix ──
        panelGaleria = new JPanel(new WrapLayout(FlowLayout.LEFT, 14, 14));
        panelGaleria.setBackground(C_DARK);

        JScrollPane scrollGaleria = new JScrollPane(panelGaleria);
        scrollGaleria.setBorder(BorderFactory.createEmptyBorder());
        scrollGaleria.setBackground(C_DARK);
        scrollGaleria.getViewport().setBackground(C_DARK);
        scrollGaleria.getVerticalScrollBar().setUnitIncrement(20);
        scrollGaleria.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        panel.add(buscarPanel,  BorderLayout.NORTH);
        panel.add(scrollGaleria, BorderLayout.CENTER);
        return panel;
    }

    // ══════════════════════════════════════════
    // PANEL VENTAS
    // ══════════════════════════════════════════
    private JPanel panelVentas() {
    JPanel panel = new JPanel(new BorderLayout(12, 12));
    panel.setBackground(C_DARK);
    panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

    // ── Panel izquierdo: formulario ──
    JPanel izq = new JPanel(new BorderLayout(0, 12));
    izq.setBackground(new Color(25, 35, 70));
    izq.setPreferredSize(new Dimension(360, 0));
    izq.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(60, 80, 140), 1),
        BorderFactory.createEmptyBorder(15, 15, 15, 15)));

    JLabel lblTitVenta = new JLabel("💰  Registrar Venta / Renta");
    lblTitVenta.setFont(new Font("Segoe UI", Font.BOLD, 15));
    lblTitVenta.setForeground(new Color(255, 200, 50));
    lblTitVenta.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(220, 50, 65)),
        BorderFactory.createEmptyBorder(0, 0, 12, 0)));

    JPanel form = new JPanel(new GridBagLayout());
    form.setBackground(new Color(25, 35, 70));

    txtIdVenta_Pelicula = campoOscuro();
    txtCantidad         = campoOscuro();
    txtTotal            = campoOscuro();
    txtFecha            = campoOscuro();
    cbTipo = new JComboBox<>(new String[]{"venta", "renta"});
    cbTipo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    cbTipo.setBackground(new Color(35, 50, 95));
    cbTipo.setForeground(C_WHITE);

    GridBagConstraints g = new GridBagConstraints();
    g.fill = GridBagConstraints.HORIZONTAL;
    g.insets = new Insets(8, 0, 8, 8);

    g.gridx=0; g.gridy=0; g.weightx=0.4; form.add(labelOscuro("ID Película:"), g);
    g.gridx=1; g.weightx=0.6;             form.add(txtIdVenta_Pelicula, g);

    g.gridx=0; g.gridy=1; g.weightx=0.4; form.add(labelOscuro("Tipo:"), g);
    g.gridx=1; g.weightx=0.6;             form.add(cbTipo, g);

    g.gridx=0; g.gridy=2; g.weightx=0.4; form.add(labelOscuro("Cantidad:"), g);
    g.gridx=1; g.weightx=0.6;             form.add(txtCantidad, g);

    g.gridx=0; g.gridy=3; g.weightx=0.4; form.add(labelOscuro("Total ($):"), g);
    g.gridx=1; g.weightx=0.6;             form.add(txtTotal, g);

    g.gridx=0; g.gridy=4; g.weightx=0.4; form.add(labelOscuro("Fecha (yyyy-MM-dd):"), g);
    g.gridx=1; g.weightx=0.6;             form.add(txtFecha, g);

    // Nota informativa
    JLabel lblNota = new JLabel("💡 El stock se descuenta automáticamente");
    lblNota.setFont(new Font("Segoe UI", Font.ITALIC, 11));
    lblNota.setForeground(new Color(100, 200, 120));
    g.gridx=0; g.gridy=5; g.gridwidth=2;
    form.add(lblNota, g);

    btnRegistrarVenta = botonOscuro("💾  Registrar", new Color(50, 100, 200));
    btnListarVenta    = botonOscuro("☰  Listar",     new Color(40, 170, 90));

    JPanel btnsV = new JPanel(new GridLayout(1, 2, 10, 0));
    btnsV.setBackground(new Color(25, 35, 70));
    btnsV.add(btnRegistrarVenta);
    btnsV.add(btnListarVenta);

    izq.add(lblTitVenta, BorderLayout.NORTH);
    izq.add(form,        BorderLayout.CENTER);
    izq.add(btnsV,       BorderLayout.SOUTH);

    // ── Panel derecho: historial ──
    JPanel der = new JPanel(new BorderLayout(0, 8));
    der.setBackground(C_DARK);

    JLabel lblHist = new JLabel("  📋  Historial de Ventas y Rentas");
    lblHist.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblHist.setForeground(new Color(255, 200, 50));
    lblHist.setOpaque(true);
    lblHist.setBackground(new Color(25, 35, 70));
    lblHist.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

    jtVentas = new JTable();
    estilizarTablaOscura(jtVentas);
    JScrollPane scroll = new JScrollPane(jtVentas);
    scroll.setBorder(BorderFactory.createLineBorder(new Color(60, 80, 140), 1));
    scroll.getViewport().setBackground(new Color(20, 28, 58));

    der.add(lblHist, BorderLayout.NORTH);
    der.add(scroll,  BorderLayout.CENTER);

    panel.add(izq, BorderLayout.WEST);
    panel.add(der, BorderLayout.CENTER);
    return panel;
}
    private JPanel panelDevoluciones() {
    JPanel panel = new JPanel(new BorderLayout(12, 12));
    panel.setBackground(C_DARK);
    panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

    // ── Formulario ──
    JPanel izq = new JPanel(new BorderLayout(0, 12));
    izq.setBackground(new Color(25, 35, 70));
    izq.setPreferredSize(new Dimension(360, 0));
    izq.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(60, 80, 140), 1),
        BorderFactory.createEmptyBorder(15, 15, 15, 15)));

    JLabel lblTit = new JLabel("🔄  Registrar Devolución");
    lblTit.setFont(new Font("Segoe UI", Font.BOLD, 15));
    lblTit.setForeground(new Color(255, 200, 50));
    lblTit.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(40, 170, 90)),
        BorderFactory.createEmptyBorder(0, 0, 12, 0)));

    JPanel form = new JPanel(new GridBagLayout());
    form.setBackground(new Color(25, 35, 70));

    txtIdVentaDev  = campoOscuro();
    txtMotivoDev   = campoOscuro();
    txtFechaDev    = campoOscuro();

    GridBagConstraints g = new GridBagConstraints();
    g.fill = GridBagConstraints.HORIZONTAL;
    g.insets = new Insets(8, 0, 8, 8);

    g.gridx=0; g.gridy=0; g.weightx=0.4; form.add(labelOscuro("ID Venta:"), g);
    g.gridx=1; g.weightx=0.6;             form.add(txtIdVentaDev, g);

    g.gridx=0; g.gridy=1; g.weightx=0.4; form.add(labelOscuro("Motivo:"), g);
    g.gridx=1; g.weightx=0.6;             form.add(txtMotivoDev, g);

    g.gridx=0; g.gridy=2; g.weightx=0.4; form.add(labelOscuro("Fecha (yyyy-MM-dd):"), g);
    g.gridx=1; g.weightx=0.6;             form.add(txtFechaDev, g);

    JLabel lblNota = new JLabel("💡 El stock se restaura automáticamente");
    lblNota.setFont(new Font("Segoe UI", Font.ITALIC, 11));
    lblNota.setForeground(new Color(100, 200, 120));
    g.gridx=0; g.gridy=3; g.gridwidth=2;
    form.add(lblNota, g);

    btnRegistrarDevolucion = botonOscuro("🔄  Registrar Devolución", new Color(40, 170, 90));
    btnListarDevoluciones  = botonOscuro("☰  Listar",               new Color(130, 50, 180));

    JPanel btns = new JPanel(new GridLayout(1, 2, 10, 0));
    btns.setBackground(new Color(25, 35, 70));
    btns.add(btnRegistrarDevolucion);
    btns.add(btnListarDevoluciones);

    izq.add(lblTit, BorderLayout.NORTH);
    izq.add(form,   BorderLayout.CENTER);
    izq.add(btns,   BorderLayout.SOUTH);

    // ── Historial ──
    JPanel der = new JPanel(new BorderLayout(0, 8));
    der.setBackground(C_DARK);

    JLabel lblHist = new JLabel("  📋  Historial de Devoluciones");
    lblHist.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblHist.setForeground(new Color(255, 200, 50));
    lblHist.setOpaque(true);
    lblHist.setBackground(new Color(25, 35, 70));
    lblHist.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

    jtDevoluciones = new JTable();
    estilizarTablaOscura(jtDevoluciones);
    JScrollPane scroll = new JScrollPane(jtDevoluciones);
    scroll.setBorder(BorderFactory.createLineBorder(new Color(60, 80, 140), 1));
    scroll.getViewport().setBackground(new Color(20, 28, 58));

    der.add(lblHist, BorderLayout.NORTH);
    der.add(scroll,  BorderLayout.CENTER);

    panel.add(izq, BorderLayout.WEST);
    panel.add(der, BorderLayout.CENTER);
    return panel;
}
    private JTextField campoOscuro() {
    JTextField t = new JTextField();
    t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    t.setBackground(new Color(35, 50, 95));
    t.setForeground(Color.WHITE);
    t.setCaretColor(Color.WHITE);
    t.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(80, 100, 160), 1),
        BorderFactory.createEmptyBorder(5, 10, 5, 10)));
    return t;
}

private JLabel labelOscuro(String txt) {
    JLabel l = new JLabel(txt);
    l.setFont(new Font("Segoe UI", Font.BOLD, 12));
    l.setForeground(new Color(200, 210, 235));
    return l;
}

private JButton botonOscuro(String txt, Color c) {
    JButton b = new JButton(txt);
    b.setFont(new Font("Segoe UI", Font.BOLD, 12));
    b.setBackground(c); b.setForeground(C_WHITE);
    b.setFocusPainted(false); b.setBorderPainted(false);
    b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    b.setPreferredSize(new Dimension(150, 36));
    return b;
}

private void estilizarTablaOscura(JTable t) {
    t.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    t.setRowHeight(30);
    t.setBackground(new Color(20, 28, 58));
    t.setForeground(new Color(200, 210, 235));
    t.setGridColor(new Color(50, 65, 110));
    t.setSelectionBackground(new Color(50, 100, 200, 120));
    t.setSelectionForeground(Color.WHITE);
    JTableHeader h = t.getTableHeader();
    h.setFont(new Font("Segoe UI", Font.BOLD, 12));
    h.setBackground(new Color(25, 35, 70));
    h.setForeground(new Color(255, 200, 50));
    h.setPreferredSize(new Dimension(0, 38));
    t.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean sel, boolean focus, int row, int col) {
            Component c = super.getTableCellRendererComponent(
                table, value, sel, focus, row, col);
            if (!sel) {
                c.setBackground(row % 2 == 0
                    ? new Color(20, 28, 58) : new Color(28, 38, 75));
                c.setForeground(new Color(200, 210, 235));
            }
            return c;
        }
    });
}

    private void initComponents() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(C_BG);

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

        JTabbedPane tabs = new JTabbedPane();
tabs.setFont(new Font("Segoe UI", Font.BOLD, 13));
tabs.setBackground(C_HEADER);
tabs.setForeground(C_WHITE);

JPanel tabPeliculas = new JPanel(new BorderLayout());
tabPeliculas.add(panelIzquierdo(), BorderLayout.WEST);
tabPeliculas.add(panelDerecho(),   BorderLayout.CENTER);

tabs.addTab("  🎬  Películas  ",         tabPeliculas);
tabs.addTab("  💰  Ventas / Rentas  ",   panelVentas());
tabs.addTab("  🔄  Devoluciones  ",      panelDevoluciones());
    }

    // ── WrapLayout para que las tarjetas hagan salto de línea automático ──
    public static class WrapLayout extends FlowLayout {
        public WrapLayout(int align, int hgap, int vgap) {
            super(align, hgap, vgap);
        }
        @Override
        public Dimension preferredLayoutSize(Container target) {
            return layoutSize(target, true);
        }
        @Override
        public Dimension minimumLayoutSize(Container target) {
            return layoutSize(target, false);
        }
        private Dimension layoutSize(Container target, boolean preferred) {
            synchronized (target.getTreeLock()) {
                int targetWidth = target.getSize().width;
                if (targetWidth == 0) targetWidth = Integer.MAX_VALUE;
                int hgap = getHgap(), vgap = getVgap();
                Insets insets = target.getInsets();
                int maxWidth = targetWidth - (insets.left + insets.right + hgap * 2);
                int x = 0, y = insets.top + vgap, rowHeight = 0;
                for (int i = 0; i < target.getComponentCount(); i++) {
                    Component c = target.getComponent(i);
                    if (c.isVisible()) {
                        Dimension d = preferred ? c.getPreferredSize() : c.getMinimumSize();
                        if (x + d.width > maxWidth && x > 0) {
                            y += rowHeight + vgap;
                            x = 0; rowHeight = 0;
                        }
                        x += d.width + hgap;
                        rowHeight = Math.max(rowHeight, d.height);
                    }
                }
                y += rowHeight + vgap + insets.bottom;
                return new Dimension(targetWidth, y);
            }
        }
    }
}   