/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import configuracion.CConexion;
import java.sql.*;
import javax.swing.JOptionPane;

public class VentaDAO implements IVentaDAO {

    // Crear nueva factura
    @Override
    public void crearFactura(int idCliente) {
        String sql = "INSERT INTO factura (fechaFactura, fkcliente) VALUES (curdate(), ?)";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idCliente);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Factura creada correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al crear factura: " + e.toString());
        }
    }

    // Insertar detalles de la venta (productos vendidos)
    @Override
    public void registrarDetalleVenta(int idProducto, int cantidad, double precioVenta) {
        String sql = "INSERT INTO detalle (fkfactura, fkproducto, cantidad, precioVenta) VALUES ((SELECT MAX(idfactura) FROM factura), ?, ?, ?)";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idProducto);
            ps.setInt(2, cantidad);
            ps.setDouble(3, precioVenta);
            ps.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar detalle venta: " + e.toString());
        }
    }

    // Actualizar stock del producto
    @Override
    public void actualizarStock(int idProducto, int cantidadVendida) {
        String sql = "UPDATE producto SET stock = stock - ? WHERE idproducto = ?";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, cantidadVendida);
            ps.setInt(2, idProducto);
            ps.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar stock: " + e.toString());
        }
    }

    // Obtener el id de la última factura
    @Override
    public int obtenerUltimaFactura() {
        String sql = "SELECT MAX(idfactura) AS UltimaFactura FROM factura";
        int ultimaFactura = 0;
        try {
            Connection con = CConexion.getInstancia().getConexion();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) {
                ultimaFactura = rs.getInt("UltimaFactura");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener última factura: " + e.toString());
        }
        return ultimaFactura;
    }
}
