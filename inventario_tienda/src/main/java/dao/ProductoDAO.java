package dao;

import conexion.Conexion;
import modelo.Productos;
import java.sql.*;
import java.util.*;

public class ProductoDAO {

    public void agregar(String nombre, double precio, int existencias, int categoriaId) throws SQLException {

    Connection cn = Conexion.getConexion();

    String buscar = "SELECT id, existencias FROM productos WHERE LOWER(nombre)=LOWER(?)";

    PreparedStatement psBuscar = cn.prepareStatement(buscar);
    psBuscar.setString(1, nombre);

    ResultSet rs = psBuscar.executeQuery();

    if(rs.next()){

        int id = rs.getInt("id");
        int stockActual = rs.getInt("existencias");

        String actualizar =
                "UPDATE productos " +
                "SET existencias=? " +
                "WHERE id=?";

        PreparedStatement psActualizar =
                cn.prepareStatement(actualizar);

        psActualizar.setInt(
                1,
                stockActual + existencias);

        psActualizar.setInt(2, id);

        psActualizar.executeUpdate();

    }else{

        String insertar =
                "INSERT INTO productos(nombre, precio, existencias, categoria_id) " +
                "VALUES(?,?,?,?)";

        PreparedStatement psInsertar =
                cn.prepareStatement(insertar);

        psInsertar.setString(1, nombre);
        psInsertar.setDouble(2, precio);
        psInsertar.setInt(3, existencias);
        psInsertar.setInt(4, categoriaId);

        psInsertar.executeUpdate();
    }

    cn.close();
}

    public void actualizarExistencias(
            int id,
            int nuevasExistencias)
            throws SQLException {

        String sql =
            "UPDATE productos SET existencias=? WHERE id=?";

        try(Connection cn = Conexion.getConexion();
            PreparedStatement ps =
                    cn.prepareStatement(sql)) {

            ps.setInt(1, nuevasExistencias);
            ps.setInt(2, id);

            ps.executeUpdate();
        }
    }

    public List<Productos> listar()
            throws SQLException {

        List<Productos> lista =
                new ArrayList<>();

        String sql =
            "SELECT * FROM productos";

        try(Connection cn = Conexion.getConexion();
            Statement st =
                    cn.createStatement();
            ResultSet rs =
                    st.executeQuery(sql)) {

            while(rs.next()) {

                lista.add(
                    new Productos(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("existencias"),
                        rs.getInt("categoria_id")
                    )
                );
            }
        }

        return lista;
    }

    public Productos buscarPorId(int id)
            throws SQLException {

        String sql =
            "SELECT * FROM productos WHERE id=?";

        try(Connection cn = Conexion.getConexion();
            PreparedStatement ps =
                    cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs =
                ps.executeQuery();

            if(rs.next()) {

                return new Productos(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getDouble("precio"),
                    rs.getInt("existencias"),
                    rs.getInt("categoria_id")
                );
            }
        }

        return null;
    }

    public void eliminar(int id)
            throws SQLException {

        String sql =
            "DELETE FROM productos WHERE id=?";

        try(Connection cn = Conexion.getConexion();
            PreparedStatement ps =
                    cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
        }
    }
}