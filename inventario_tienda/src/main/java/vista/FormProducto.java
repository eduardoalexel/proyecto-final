package vista;

import dao.ProductoDAO;
import dao.CategoriaDAO;
import modelo.Categoria;
import modelo.Productos;

import javax.swing.*;
import javax.swing.table.*;
import javax.swing.event.*;
import java.awt.*;
import java.util.List;

public class FormProducto extends JFrame {

    private JTextField txtNombre = new JTextField();
    private JTextField txtPrecio = new JTextField();
    private JTextField txtExistencias = new JTextField();
    private JTextField txtBuscar = new JTextField();

    private JComboBox<String> cmbCat = new JComboBox<>();

    private DefaultTableModel modelo = new DefaultTableModel(
        new String[]{"ID","Nombre","Precio","Stock","Categoría"},0);

    private JTable tabla = new JTable(modelo);

    private ProductoDAO pDao = new ProductoDAO();
    private CategoriaDAO cDao = new CategoriaDAO();

    private List<Categoria> categorias;

    public FormProducto() {

        setTitle("Gestionar Productos");
        setSize(700, 550);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(10,10));
        main.setBackground(new Color(30,30,45));
        main.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel titulo = new JLabel("📦 Productos");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);

        JPanel form = new JPanel(new GridLayout(4,4,10,10));
        form.setOpaque(false);

        txtNombre = campo();
        txtPrecio = campo();
        txtExistencias = campo();
        txtBuscar = campo();

        cmbCat.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbCat.setBackground(new Color(45,45,65));
        cmbCat.setForeground(Color.WHITE);

        form.add(etiqueta("Nombre:"));
        form.add(txtNombre);

        form.add(etiqueta("Precio:"));
        form.add(txtPrecio);

        form.add(etiqueta("Existencias:"));
        form.add(txtExistencias);

        form.add(etiqueta("Categoría:"));
        form.add(cmbCat);

        JButton btnAgregar = boton("+ Agregar", new Color(16,185,129));
        JButton btnActualizar = boton("Actualizar", new Color(99,102,241));
        JButton btnEliminar = boton("Eliminar", new Color(239,68,68));
        JButton btnLimpiar = boton("Limpiar", new Color(107,114,128));

        form.add(btnAgregar);
        form.add(btnActualizar);
        form.add(btnEliminar);
        form.add(btnLimpiar);

        JPanel panelBuscar = new JPanel(new BorderLayout(10,0));
        panelBuscar.setOpaque(false);
        panelBuscar.add(etiqueta("Buscar Producto:"), BorderLayout.WEST);
        panelBuscar.add(txtBuscar, BorderLayout.CENTER);

        estilizarTabla(tabla);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(new Color(45,45,65));

        btnAgregar.addActionListener(e -> {
            try {

                String nombre = txtNombre.getText().trim();
                double precio = Double.parseDouble(txtPrecio.getText().trim());
                int exist = Integer.parseInt(txtExistencias.getText().trim());

                int catId =
                    categorias.get(cmbCat.getSelectedIndex()).getId();

                pDao.agregar(nombre, precio, exist, catId);

                JOptionPane.showMessageDialog(this,
                    "Producto agregado correctamente");

                limpiarCampos();
                cargarTabla();

            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage());
            }
        });

        btnActualizar.addActionListener(e -> cargarTabla());

        btnLimpiar.addActionListener(e -> limpiarCampos());

        btnEliminar.addActionListener(e -> {

            int fila = tabla.getSelectedRow();

            if(fila == -1) {
                JOptionPane.showMessageDialog(this,
                    "Selecciona un producto.");
                return;
            }

            int id = Integer.parseInt(
                modelo.getValueAt(fila,0).toString()
            );

            int op = JOptionPane.showConfirmDialog(
                this,
                "¿Eliminar producto?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
            );

            if(op == JOptionPane.YES_OPTION) {

                try {

                    pDao.eliminar(id);

                    cargarTabla();

                    JOptionPane.showMessageDialog(this,
                        "Producto eliminado.");

                } catch(Exception ex) {

                    JOptionPane.showMessageDialog(this,
                        ex.getMessage());
                }
            }
        });

        cargarCategorias();
        cargarTabla();

        TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(modelo);

        tabla.setRowSorter(sorter);

        txtBuscar.getDocument().addDocumentListener(
            new DocumentListener() {

                private void buscar() {

                    String texto = txtBuscar.getText();

                    if(texto.trim().isEmpty()) {

                        sorter.setRowFilter(null);

                    } else {

                        sorter.setRowFilter(
                            RowFilter.regexFilter(
                                "(?i)" + texto
                            )
                        );
                    }
                }

                public void insertUpdate(DocumentEvent e) {
                    buscar();
                }

                public void removeUpdate(DocumentEvent e) {
                    buscar();
                }

                public void changedUpdate(DocumentEvent e) {
                    buscar();
                }
            }
        );

        JPanel top = new JPanel(new BorderLayout(0,8));
        top.setOpaque(false);
        top.add(titulo, BorderLayout.NORTH);
        top.add(form, BorderLayout.CENTER);
        top.add(panelBuscar, BorderLayout.SOUTH);

        main.add(top, BorderLayout.NORTH);
        main.add(scroll, BorderLayout.CENTER);

        setContentPane(main);
    }

    private void limpiarCampos() {

        txtNombre.setText("");
        txtPrecio.setText("");
        txtExistencias.setText("");

        if(cmbCat.getItemCount() > 0)
            cmbCat.setSelectedIndex(0);
    }

    private void cargarCategorias() {

        try {

            categorias = cDao.listar();

            cmbCat.removeAllItems();

            for(Categoria c : categorias) {
                cmbCat.addItem(c.getNombre());
            }

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage());
        }
    }

    private void cargarTabla() {

        try {

            modelo.setRowCount(0);

            for(Productos p : pDao.listar()) {

                String categoria = "";

                for(Categoria c : categorias) {

                    if(c.getId() == p.getCategoriaId()) {

                        categoria = c.getNombre();
                        break;
                    }
                }

                modelo.addRow(new Object[]{
                    p.getId(),
                    p.getNombre(),
                    "$" + p.getPrecio(),
                    p.getExistencias(),
                    categoria
                });
            }

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage());
        }
    }

    private JTextField campo() {

        JTextField t = new JTextField();

        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setBackground(new Color(45,45,65));
        t.setForeground(Color.WHITE);
        t.setCaretColor(Color.WHITE);

        return t;
    }

    private JLabel etiqueta(String texto) {

        JLabel l = new JLabel(texto);
        l.setForeground(new Color(150,150,180));
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        return l;
    }

    private JButton boton(String texto, Color color) {

        JButton b = new JButton(texto);

        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);

        return b;
    }

    private void estilizarTabla(JTable t) {

        t.setBackground(new Color(45,45,65));
        t.setForeground(Color.WHITE);
        t.setRowHeight(28);

        t.getTableHeader().setBackground(
            new Color(16,185,129)
        );

        t.getTableHeader().setForeground(Color.WHITE);
    }
}
