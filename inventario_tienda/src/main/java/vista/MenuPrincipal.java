package vista;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        setTitle("Control de Inventario");
        setSize(420, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal con fondo oscuro
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(30, 30, 45));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 30, 45));
        header.setBorder(BorderFactory.createEmptyBorder(30, 20, 20, 20));


        JLabel titulo = new JLabel("Control de Inventario", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);

        JLabel subtitulo = new JLabel("Gestiona tu tienda facilmente", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(150, 150, 180));

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 4));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(subtitulo);
        header.add(textos, BorderLayout.CENTER);

        // Panel de botones
        JPanel botones = new JPanel(new GridLayout(4, 1, 0, 12));
        botones.setBackground(new Color(30, 30, 45));
        botones.setBorder(BorderFactory.createEmptyBorder(10, 30, 30, 30));

        JButton btnCategoria = crearBoton("🏷  Gestionar Categorías", new Color(99, 102, 241));
        JButton btnProducto  = crearBoton("📦  Gestionar Productos",  new Color(16, 185, 129));
        JButton btnVenta     = crearBoton("💰  Registrar Venta",      new Color(245, 158, 11));
        JButton btnSalir     = crearBoton("🚪  Salir",                new Color(239, 68, 68));

        btnCategoria.addActionListener(e -> new FormCategoria().setVisible(true));
        btnProducto.addActionListener(e  -> new FormProducto().setVisible(true));
        btnVenta.addActionListener(e     -> new FormVenta().setVisible(true));
        btnSalir.addActionListener(e     -> System.exit(0));

        botones.add(btnCategoria);
        botones.add(btnProducto);
        botones.add(btnVenta);
        botones.add(btnSalir);

        main.add(header, BorderLayout.NORTH);
        main.add(botones, BorderLayout.CENTER);

        setContentPane(main);
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        // Efecto hover
        Color hover = color.darker();
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(hover);
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(color);
            }
        });

        return btn;
    }
}