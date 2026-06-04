package vista;

import dao.CategoriaDAO;
import modelo.Categoria;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

public class FormCategoria extends JFrame {

    private JTextField txtNombre = new JTextField();
    private DefaultTableModel modelo = new DefaultTableModel(
        new String[]{"ID", "Nombre"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private JTable tabla = new JTable(modelo);
    private CategoriaDAO dao = new CategoriaDAO();

    public FormCategoria() {
        setTitle("Gestionar Categorias");
        setSize(420, 420);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(new Color(30, 30, 45));
        main.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título
        JLabel titulo = new JLabel("Categorias");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);

        // Formulario agregar
        JPanel form = new JPanel(new BorderLayout(8, 8));
        form.setOpaque(false);
        form.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        JLabel lbl = new JLabel("Nombre:");
        lbl.setForeground(new Color(150, 150, 180));
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        txtNombre.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtNombre.setBackground(new Color(45, 45, 65));
        txtNombre.setForeground(Color.WHITE);
        txtNombre.setCaretColor(Color.WHITE);
        txtNombre.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(99, 102, 241), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)));

        JButton btnAgregar  = boton("+ Agregar",  new Color(99, 102, 241));
        JButton btnEliminar = boton("🗑 Eliminar", new Color(239, 68, 68));

        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 8, 0));
        btnPanel.setOpaque(false);
        btnPanel.add(btnAgregar);
        btnPanel.add(btnEliminar);

        form.add(lbl,       BorderLayout.NORTH);
        form.add(txtNombre, BorderLayout.CENTER);
        form.add(btnPanel,  BorderLayout.SOUTH);

        // Tabla
        tabla.setBackground(new Color(45, 45, 65));
        tabla.setForeground(Color.WHITE);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setRowHeight(28);
        tabla.setGridColor(new Color(60, 60, 80));
        tabla.getTableHeader().setBackground(new Color(99, 102, 241));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabla.setSelectionBackground(new Color(99, 102, 241));
        tabla.setSelectionForeground(Color.WHITE);

        // Ocultar columna ID
        tabla.getColumnModel().getColumn(0).setMinWidth(0);
        tabla.getColumnModel().getColumn(0).setMaxWidth(0);
        tabla.getColumnModel().getColumn(0).setWidth(0);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(new Color(45, 45, 65));
        scroll.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 80)));

        // Agregar
        btnAgregar.addActionListener(e -> {
            try {
                String n = txtNombre.getText().trim();
                if (n.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                        "⚠️ Escribe un nombre.",
                        "Campo vacío", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                dao.agregar(n);
                txtNombre.setText("");
                cargarTabla();
                JOptionPane.showMessageDialog(this,
                    "✅ Categoría agregada.",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        // Eliminar
        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this,
                    "⚠️ Selecciona una categoria de la tabla.",
                    "Sin seleccion", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id     = (int) modelo.getValueAt(fila, 0);
            String nom = (String) modelo.getValueAt(fila, 1);
            int conf = JOptionPane.showConfirmDialog(this,
                "¿Eliminar la categoria \"" + nom + "\"?",
                "Confirmar", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            if (conf == JOptionPane.YES_OPTION) {
                try {
                    dao.eliminar(id);
                    cargarTabla();
                    JOptionPane.showMessageDialog(this,
                        "✅ Categoria eliminada.",
                        "Exito", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                        "Error: " + ex.getMessage());
                }
            }
        });

        cargarTabla();

        JPanel top = new JPanel(new BorderLayout(0, 8));
        top.setOpaque(false);
        top.add(titulo, BorderLayout.NORTH);
        top.add(form,   BorderLayout.CENTER);

        main.add(top,    BorderLayout.NORTH);
        main.add(scroll, BorderLayout.CENTER);
        setContentPane(main);
    }

    private void cargarTabla() {
        try {
            modelo.setRowCount(0);
            List<Categoria> lista = dao.listar();
            for (Categoria c : lista)
                modelo.addRow(new Object[]{c.getId(), c.getNombre()});
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private JButton boton(String texto, Color color) {
        JButton b = new JButton(texto);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                b.setBackground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                b.setBackground(color);
            }
        });
        return b;
    }
}