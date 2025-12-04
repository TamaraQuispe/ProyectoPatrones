/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import configuracion.CConexion;
import modelos.ModeloProducto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ProductoDAO implements IProductoDAO {

    // Obtener lista completa de productos
    @Override
    public List<ModeloProducto> obtenerProductos() {
        List<ModeloProducto> lista = new ArrayList<>();
        String sql = "SELECT idproducto, nombre, precioProducto, stock FROM producto";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                ModeloProducto producto = new ModeloProducto();
                producto.setIdProducto(rs.getInt("idproducto"));
                producto.setNombre(rs.getString("nombre"));
                producto.setPrecioProducto(rs.getDouble("precioProducto"));
                producto.setStockProducto(rs.getInt("stock"));
                lista.add(producto);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener productos: " + e.toString());
        }
        return lista;
    }

    // Agregar producto
    @Override
    public void agregarProducto(ModeloProducto producto) {
        String sql = "INSERT INTO producto (nombre, precioProducto, stock) VALUES (?, ?, ?)";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecioProducto());
            ps.setInt(3, producto.getStockProducto());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Producto agregado correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar producto: " + e.toString());
        }
    }

    // Modificar producto
    @Override
    public void modificarProducto(ModeloProducto producto) {
        String sql = "UPDATE producto SET nombre = ?, precioProducto = ?, stock = ? WHERE idproducto = ?";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecioProducto());
            ps.setInt(3, producto.getStockProducto());
            ps.setInt(4, producto.getIdProducto());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Producto modificado correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al modificar producto: " + e.toString());
        }
    }

    // Eliminar producto
    @Override
    public void eliminarProducto(int idProducto) {
        String sql = "DELETE FROM producto WHERE idproducto = ?";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idProducto);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Producto eliminado correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar producto: " + e.toString());
        }
    }

    // Buscar producto por nombre (para búsqueda desde formulario)
    @Override
    public List<ModeloProducto> buscarProductoPorNombre(String nombreBuscar) {
        List<ModeloProducto> lista = new ArrayList<>();
        String sql = "SELECT idproducto, nombre, precioProducto, stock FROM producto WHERE nombre LIKE ?";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + nombreBuscar + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ModeloProducto producto = new ModeloProducto();
                producto.setIdProducto(rs.getInt("idproducto"));
                producto.setNombre(rs.getString("nombre"));
                producto.setPrecioProducto(rs.getDouble("precioProducto"));
                producto.setStockProducto(rs.getInt("stock"));
                lista.add(producto);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar producto: " + e.toString());
        }
        return lista;
    }
}
