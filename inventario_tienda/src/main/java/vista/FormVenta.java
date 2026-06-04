package vista;

import dao.VentaDAO;
import dao.ProductoDAO;
import conexion.Conexion;
import modelo.Productos;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;
import java.util.List;

public class FormVenta extends JFrame {

    private JComboBox<Productos> cmbProductos = new JComboBox<>();
    private JTextField txtCantidad = new JTextField();
    private JTextField txtBuscar = new JTextField();

    private DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"#", "Producto", "Cantidad", "Total", "Fecha"}, 0);

    private JTable tabla = new JTable(modelo);

    private VentaDAO dao = new VentaDAO();
    private ProductoDAO productoDAO = new ProductoDAO();

    public FormVenta() {

        setTitle("Registrar Venta");
        setSize(700, 550);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(new Color(30, 30, 45));
        main.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("💰 Ventas");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);

        JPanel form = new JPanel(new GridLayout(3, 4, 10, 10));
        form.setOpaque(false);

        cmbProductos.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbProductos.setBackground(new Color(45,45,65));
        cmbProductos.setForeground(Color.WHITE);

        txtCantidad = campo();
        txtBuscar = campo();

        form.add(etiqueta("Producto:"));
        form.add(cmbProductos);

        form.add(etiqueta("Cantidad:"));
        form.add(txtCantidad);

        JButton btnVender =
                boton("Registrar Venta",
                        new Color(245,158,11));

        JButton btnHistorial =
                boton("Actualizar",
                        new Color(99,102,241));

        JButton btnLimpiar =
                boton("Limpiar",
                        new Color(107,114,128));

        form.add(btnVender);
        form.add(btnHistorial);
        form.add(btnLimpiar);

        JPanel panelBuscar = new JPanel(new BorderLayout());
        panelBuscar.setOpaque(false);

        panelBuscar.add(
                etiqueta("Buscar Venta:"),
                BorderLayout.WEST);

        panelBuscar.add(
                txtBuscar,
                BorderLayout.CENTER);

        estilizarTabla(tabla);

        JScrollPane scroll = new JScrollPane(tabla);

        scroll.getViewport().setBackground(
                new Color(45,45,65));

        btnVender.addActionListener(e -> {

            try {

                Productos p =
                        (Productos)cmbProductos.getSelectedItem();

                if(p == null){

                    JOptionPane.showMessageDialog(
                            this,
                            "No hay productos disponibles");

                    return;
                }

                int cantidad =
                        Integer.parseInt(
                                txtCantidad.getText().trim());

                String resultado =
                        dao.registrarVenta(
                                p.getId(),
                                cantidad);

                if(resultado.startsWith("OK:")){

                    JOptionPane.showMessageDialog(
                            this,
                            resultado);

                    txtCantidad.setText("");

                    cargarProductos();
                    cargarHistorial();

                }else{

                    JOptionPane.showMessageDialog(
                            this,
                            resultado);
                }

            }catch(Exception ex){

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage());
            }
        });

        btnHistorial.addActionListener(
                e -> cargarHistorial());

        btnLimpiar.addActionListener(e -> {

            txtCantidad.setText("");

            if(cmbProductos.getItemCount() > 0){

                cmbProductos.setSelectedIndex(0);
            }
        });

        cargarProductos();
        cargarHistorial();

        TableRowSorter<DefaultTableModel> sorter =
                new TableRowSorter<>(modelo);

        tabla.setRowSorter(sorter);

        txtBuscar.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener(){

                    private void buscar(){

                        String texto =
                                txtBuscar.getText();

                        if(texto.trim().isEmpty()){

                            sorter.setRowFilter(null);

                        }else{

                            sorter.setRowFilter(
                                    RowFilter.regexFilter(
                                            "(?i)" + texto));
                        }
                    }

                    public void insertUpdate(
                            javax.swing.event.DocumentEvent e){
                        buscar();
                    }

                    public void removeUpdate(
                            javax.swing.event.DocumentEvent e){
                        buscar();
                    }

                    public void changedUpdate(
                            javax.swing.event.DocumentEvent e){
                        buscar();
                    }
                });

        JPanel top = new JPanel(
                new BorderLayout(0,8));

        top.setOpaque(false);

        top.add(titulo,
                BorderLayout.NORTH);

        top.add(form,
                BorderLayout.CENTER);

        top.add(panelBuscar,
                BorderLayout.SOUTH);

        main.add(top,
                BorderLayout.NORTH);

        main.add(scroll,
                BorderLayout.CENTER);

        setContentPane(main);
    }

    private void cargarProductos() {

        try {

            cmbProductos.removeAllItems();

            List<Productos> lista =
                    productoDAO.listar();

            for(Productos p : lista){

                if(p.getExistencias() > 0){

                    cmbProductos.addItem(p);
                }
            }

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void cargarHistorial() {

        try {

            modelo.setRowCount(0);

            String sql =
                    "SELECT v.id, p.nombre, v.cantidad, v.total, v.fecha " +
                    "FROM ventas v " +
                    "JOIN productos p ON v.producto_id = p.id " +
                    "ORDER BY v.fecha DESC";

            Connection cn =
                    Conexion.getConexion();

            ResultSet rs =
                    cn.createStatement()
                    .executeQuery(sql);

            while(rs.next()){

                modelo.addRow(new Object[]{

                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getInt("cantidad"),
                        "$" + String.format("%.2f",
                                rs.getDouble("total")),
                        rs.getTimestamp("fecha")
                });
            }

        }catch(Exception ex){

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private JTextField campo() {

        JTextField t = new JTextField();

        t.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                13));

        t.setBackground(
                new Color(45,45,65));

        t.setForeground(Color.WHITE);

        t.setCaretColor(Color.WHITE);

        return t;
    }

    private JLabel etiqueta(String texto) {

        JLabel l = new JLabel(texto);

        l.setForeground(
                new Color(150,150,180));

        l.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13));

        return l;
    }

    private JButton boton(
            String texto,
            Color color) {

        JButton b =
                new JButton(texto);

        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);

        return b;
    }

    private void estilizarTabla(JTable t) {

        t.setBackground(
                new Color(45,45,65));

        t.setForeground(Color.WHITE);

        t.setRowHeight(28);

        t.getTableHeader().setBackground(
                new Color(245,158,11));

        t.getTableHeader().setForeground(
                Color.WHITE);
    }
}