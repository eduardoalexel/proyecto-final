package dao;

import conexion.Conexion;
import modelo.Productos;
import java.sql.*;

public class VentaDAO {

    public String registrarVenta(int productoId, int cantidad) throws SQLException {
        ProductoDAO productoDAO = new ProductoDAO();
        Productos p = productoDAO.buscarPorId(productoId);

        if (p == null) {
            return "ERROR: El producto con ID " + productoId + " no existe.";
        }

        if (cantidad <= 0) {
            return "ERROR: La cantidad debe ser mayor a 0.";
        }

        if (p.getExistencias() < cantidad) {
            return "ERROR: Stock insuficiente. Solo hay " 
                + p.getExistencias() + " unidades de \"" 
                + p.getNombre() + "\" disponibles.";
        }

        if (p.getExistencias() == 0) {
            return "ERROR: El producto \"" + p.getNombre() + "\" esta agotado.";
        }

        double total = p.getPrecio() * cantidad;

        String sqlVenta = "INSERT INTO ventas(producto_id, cantidad, total) VALUES(?,?,?)";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sqlVenta)) {
            ps.setInt(1, productoId);
            ps.setInt(2, cantidad);
            ps.setDouble(3, total);
            ps.executeUpdate();
        }

        productoDAO.actualizarExistencias(productoId, p.getExistencias() - cantidad);

        return "OK: Venta registrada. " 
            + cantidad + " x \"" + p.getNombre() 
            + "\" = $" + String.format("%.2f", total);
    }

    public void listarVentas() throws SQLException {
        String sql = "SELECT v.id, p.nombre, v.cantidad, v.total, v.fecha " +
                     "FROM ventas v JOIN productos p ON v.producto_id = p.id";
        try (Connection cn = Conexion.getConexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next())
                System.out.printf("#%d | %s | Cant: %d | Total: $%.2f | %s%n",
                    rs.getInt("id"), rs.getString("nombre"),
                    rs.getInt("cantidad"), rs.getDouble("total"),
                    rs.getTimestamp("fecha"));
        }
    }
}