package co.edu.cun.dado.dao;

import co.edu.cun.dado.config.Conexion;
import co.edu.cun.dado.model.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    private String resolveTallas(String tallas, int idCategoria) {
        if (tallas != null && !tallas.trim().isEmpty()) {
            return tallas.trim();
        }
        if (idCategoria == 3) return "28, 30, 32, 34";
        if (idCategoria == 4) return "Única";
        return "S, M, L, XL";
    }

    public List<Producto> listarActivos() {
        List<Producto> lista = new ArrayList<>();
        Connection con = Conexion.getConexion();
        if (con == null) {
            System.err.println("Aviso: No hay conexion activa a PostgreSQL. Verifica que PostgreSQL este iniciado y la contraseña en Conexion.java sea correcta.");
            return lista;
        }

        String sql = "SELECT p.*, c.nombre AS categoria, pr.nombre_empresa AS proveedor FROM productos p LEFT JOIN categorias c ON p.id_categoria = c.id_categoria LEFT JOIN proveedores pr ON p.id_proveedor = pr.id_proveedor WHERE p.activo = TRUE ORDER BY p.id_producto DESC";
        try (con;
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto();
                p.setIdProducto(rs.getInt("id_producto"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));
                p.setImagen(rs.getString("imagen"));
                p.setIdCategoria(rs.getInt("id_categoria"));
                p.setTallas(resolveTallas(rs.getString("tallas"), p.getIdCategoria()));
                p.setNombreCategoria(rs.getString("categoria"));
                p.setIdProveedor(rs.getInt("id_proveedor"));
                p.setNombreProveedor(rs.getString("proveedor"));
                p.setActivo(rs.getBoolean("activo"));
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Error en ProductoDAO.listarActivos: " + e.getMessage());
        }
        return lista;
    }

    public List<Producto> listarPorCategoria(int idCategoria) {
        List<Producto> lista = new ArrayList<>();
        Connection con = Conexion.getConexion();
        if (con == null) return lista;

        String sql = "SELECT p.*, c.nombre AS categoria, pr.nombre_empresa AS proveedor FROM productos p LEFT JOIN categorias c ON p.id_categoria = c.id_categoria LEFT JOIN proveedores pr ON p.id_proveedor = pr.id_proveedor WHERE p.activo = TRUE AND p.id_categoria = ? ORDER BY p.id_producto DESC";
        try (con;
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCategoria);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Producto p = new Producto();
                    p.setIdProducto(rs.getInt("id_producto"));
                    p.setNombre(rs.getString("nombre"));
                    p.setDescripcion(rs.getString("descripcion"));
                    p.setPrecio(rs.getDouble("precio"));
                    p.setStock(rs.getInt("stock"));
                    p.setImagen(rs.getString("imagen"));
                    p.setIdCategoria(rs.getInt("id_categoria"));
                    p.setTallas(resolveTallas(rs.getString("tallas"), p.getIdCategoria()));
                    p.setNombreCategoria(rs.getString("categoria"));
                    p.setActivo(rs.getBoolean("activo"));
                    lista.add(p);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en ProductoDAO.listarPorCategoria: " + e.getMessage());
        }
        return lista;
    }

    public Producto obtenerPorId(int id) {
        Connection con = Conexion.getConexion();
        if (con == null) return null;

        String sql = "SELECT p.*, c.nombre AS categoria FROM productos p LEFT JOIN categorias c ON p.id_categoria = c.id_categoria WHERE p.id_producto = ?";
        try (con;
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Producto p = new Producto();
                    p.setIdProducto(rs.getInt("id_producto"));
                    p.setNombre(rs.getString("nombre"));
                    p.setDescripcion(rs.getString("descripcion"));
                    p.setPrecio(rs.getDouble("precio"));
                    p.setStock(rs.getInt("stock"));
                    p.setImagen(rs.getString("imagen"));
                    p.setIdCategoria(rs.getInt("id_categoria"));
                    p.setTallas(resolveTallas(rs.getString("tallas"), p.getIdCategoria()));
                    p.setNombreCategoria(rs.getString("categoria"));
                    p.setActivo(rs.getBoolean("activo"));
                    return p;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en ProductoDAO.obtenerPorId: " + e.getMessage());
        }
        return null;
    }

    public boolean insertar(Producto p) {
        Connection con = Conexion.getConexion();
        if (con == null) return false;

        String sql = "INSERT INTO productos (nombre, descripcion, precio, stock, tallas, imagen, id_categoria, activo) VALUES (?, ?, ?, ?, ?, ?, ?, TRUE)";
        try (con;
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.setString(5, resolveTallas(p.getTallas(), p.getIdCategoria()));
            ps.setString(6, p.getImagen());
            ps.setInt(7, p.getIdCategoria());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error en ProductoDAO.insertar: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Producto p) {
        Connection con = Conexion.getConexion();
        if (con == null) return false;

        String sql = "UPDATE productos SET nombre = ?, descripcion = ?, precio = ?, stock = ?, tallas = ?, imagen = ?, id_categoria = ? WHERE id_producto = ?";
        try (con;
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.setString(5, resolveTallas(p.getTallas(), p.getIdCategoria()));
            ps.setString(6, p.getImagen());
            ps.setInt(7, p.getIdCategoria());
            ps.setInt(8, p.getIdProducto());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error en ProductoDAO.actualizar: " + e.getMessage());
            return false;
        }
    }

    public boolean cambiarEstado(int id, boolean nuevoEstado) {
        Connection con = Conexion.getConexion();
        if (con == null) return false;

        String sql = "UPDATE productos SET activo = ? WHERE id_producto = ?";
        try (con;
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setBoolean(1, nuevoEstado);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error en ProductoDAO.cambiarEstado: " + e.getMessage());
            return false;
        }
    }

    public List<Producto> listarTodosParaAdmin() {
        List<Producto> lista = new ArrayList<>();
        Connection con = Conexion.getConexion();
        if (con == null) return lista;

        String sql = "SELECT p.*, c.nombre AS categoria FROM productos p LEFT JOIN categorias c ON p.id_categoria = c.id_categoria ORDER BY p.id_producto DESC";
        try (con;
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto();
                p.setIdProducto(rs.getInt("id_producto"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));
                p.setImagen(rs.getString("imagen"));
                p.setIdCategoria(rs.getInt("id_categoria"));
                p.setTallas(resolveTallas(rs.getString("tallas"), p.getIdCategoria()));
                p.setNombreCategoria(rs.getString("categoria"));
                p.setActivo(rs.getBoolean("activo"));
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Error en ProductoDAO.listarTodosParaAdmin: " + e.getMessage());
        }
        return lista;
    }
}
